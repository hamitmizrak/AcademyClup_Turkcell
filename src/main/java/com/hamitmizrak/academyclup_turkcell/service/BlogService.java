package com.hamitmizrak.academyclup_turkcell.service;

import com.hamitmizrak.academyclup_turkcell.model.Blog;
import com.hamitmizrak.academyclup_turkcell.model.BlogCategory;
import com.hamitmizrak.academyclup_turkcell.repo.BlogCategoryRepository;
import com.hamitmizrak.academyclup_turkcell.repo.BlogRepository;
import com.hamitmizrak.academyclup_turkcell.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationOperation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final BlogRepository repo;
    private final BlogCategoryRepository categoryRepo;
    private final MongoTemplate mongo;

    @Transactional
    public Blog create(Blog b){
        // Kategori var mı?
        BlogCategory cat = categoryRepo.findById(b.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found: "+b.getCategoryId()));

        // Slug benzersiz
        String slug = SlugUtil.toSlug(b.getTitle());
        String base = slug;
        int i=1;
        while (repo.existsBySlug(slug)) slug = base + "-" + (++i);
        b.setSlug(slug);

        return repo.save(b);
    }

    @Transactional
    public Blog update(String id, Blog patch){
        Blog cur = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Blog not found: "+id));

        if (patch.getTitle() != null && !patch.getTitle().isBlank() && !patch.getTitle().equals(cur.getTitle())){
            cur.setTitle(patch.getTitle());
            String slug = SlugUtil.toSlug(patch.getTitle());
            String base = slug; int i=1;
            while (repo.existsBySlug(slug) && !Objects.equals(cur.getSlug(), slug)) slug = base + "-" + (++i);
            cur.setSlug(slug);
        }
        if (patch.getContent() != null) cur.setContent(patch.getContent());
        if (patch.getTags() != null) cur.setTags(patch.getTags());
        if (patch.getPublished() != null) cur.setPublished(patch.getPublished());

        if (patch.getCategoryId() != null && !patch.getCategoryId().isBlank()
                && !Objects.equals(patch.getCategoryId(), cur.getCategoryId())){
            // yeni kategori doğrula
            categoryRepo.findById(patch.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found: "+patch.getCategoryId()));
            cur.setCategoryId(patch.getCategoryId());
        }

        return repo.save(cur);
    }

    public Slice<Blog> listBasic(String q, String categoryId, Boolean published, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        if (q != null && !q.isBlank()) {
            return repo.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(q, q, pageable);
        }
        if (categoryId != null && !categoryId.isBlank()) {
            return repo.findByCategoryId(categoryId, pageable);
        }
        if (published != null) {
            return repo.findByPublished(published, pageable);
        }
        return repo.findAll(pageable);
    }

    /**
     * Blog + Category bilgisiyle slice döndürür (aggregation + $lookup).
     * NOT: Page yerine Slice kullanıyoruz.
     */
    public AggregationSlice listWithCategory(String q, String categoryId, Boolean published, int page, int size){
        List<AggregationOperation> ops = new ArrayList<>();

        List<Criteria> ands = new ArrayList<>();
        if (q != null && !q.isBlank()) {
            ands.add(new Criteria().orOperator(
                    Criteria.where("title").regex(q, "i"),
                    Criteria.where("content").regex(q, "i")
            ));
        }
        if (categoryId != null && !categoryId.isBlank()) {
            ands.add(Criteria.where("categoryId").is(categoryId));
        }
        if (published != null) {
            ands.add(Criteria.where("published").is(published));
        }
        if (!ands.isEmpty()) ops.add(Aggregation.match(new Criteria().andOperator(ands)));

        ops.add(Aggregation.sort(org.springframework.data.domain.Sort.by("createdAt").descending()));

        int skip = page * size;
        ops.add(Aggregation.skip(skip));
        ops.add(Aggregation.limit(size + 1)); // hasNext kontrolü için +1

        LookupOperation lookup = LookupOperation.newLookup()
                .from("blogCategories")
                .localField("categoryId")
                .foreignField("_id")
                .as("category");
        ops.add(lookup);

        Aggregation agg = Aggregation.newAggregation(ops);
        AggregationResults<Document> res = mongo.aggregate(agg, "blogs", Document.class);

        List<Document> docs = res.getMappedResults();
        boolean hasNext = false;
        if (docs.size() > size) { // +1 çekmiştik
            hasNext = true;
            docs = docs.subList(0, size);
        }
        return new AggregationSlice(docs, page, size, hasNext);
    }

    public Blog getById(String id){
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Blog not found: "+id));
    }

    public Blog getBySlug(String slug){
        return repo.findBySlug(slug).orElseThrow(() -> new IllegalArgumentException("Blog not found: "+slug));
    }

    public void delete(String id){
        repo.deleteById(id);
    }

    // ==== İç sınıf: AggregationSlice (ham Document tutar; controller DTO'ya dönüştürür) ====
    public record AggregationSlice(List<Document> items, int page, int size, boolean hasNext) {}
}
