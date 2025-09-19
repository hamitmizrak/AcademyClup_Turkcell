package com.hamitmizrak.academyclup_turkcell.service;

import com.hamitmizrak.academyclup_turkcell.model.Blog;
import com.hamitmizrak.academyclup_turkcell.model.BlogCategory;
import com.hamitmizrak.academyclup_turkcell.repo.BlogCategoryRepository;
import com.hamitmizrak.academyclup_turkcell.repo.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("!test")
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final BlogCategoryRepository categoryRepo;
    private final BlogRepository blogRepo;

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepo.count() == 0) {
            var java = categoryRepo.save(BlogCategory.builder().name("Java").slug("java").description("Java makaleleri").build());
            var devops = categoryRepo.save(BlogCategory.builder().name("DevOps").slug("devops").description("DevOps notları").build());

            blogRepo.save(Blog.builder()
                    .title("Spring Boot 3 En İyi Uygulamalar")
                    .slug("spring-boot-3-en-iyi-uygulamalar")
                    .content("Prod-ready ipuçları")
                    .categoryId(java.getId())
                    .published(true)
                    .tags(List.of("spring","java"))
                    .build());

            blogRepo.save(Blog.builder()
                    .title("CI/CD ile Docker Pipeline")
                    .slug("ci-cd-ile-docker-pipeline")
                    .content("GitLab/GitHub Actions örnekleri")
                    .categoryId(devops.getId())
                    .published(false)
                    .tags(List.of("docker","cicd"))
                    .build());
        }
    }
}
