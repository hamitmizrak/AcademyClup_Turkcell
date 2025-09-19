// Runs automatically on first MongoDB container start
// Creates unique indexes and sample data
db = db.getSiblingDB('blogdb');

// Categories collection
db.createCollection('blog_categories');
db.blog_categories.createIndex({ slug: 1 }, { unique: true });

// Blogs collection
db.createCollection('blogs');
db.blogs.createIndex({ slug: 1 }, { unique: true });
db.blogs.createIndex({ categoryId: 1, createdAt: -1 });

// Sample data
const cat1Id = ObjectId();
const cat2Id = ObjectId();
db.blog_categories.insertMany([
  { _id: cat1Id, name: 'Java', slug: 'java', description: 'Java articles', isActive: true },
  { _id: cat2Id, name: 'MongoDB', slug: 'mongodb', description: 'MongoDB tips', isActive: true }
]);

db.blogs.insertMany([
  { title: 'Spring Boot with MongoDB', slug: 'spring-boot-with-mongodb', content: 'Content...', categoryId: cat2Id.str, published: true, createdAt: new Date(), updatedAt: new Date() },
  { title: 'Records in Java 21', slug: 'records-in-java-21', content: 'Content...', categoryId: cat1Id.str, published: false, createdAt: new Date(), updatedAt: new Date() }
]);
