#!/usr/bin/env bash
set -euo pipefail

echo "[seed] örnek kategori & blog ekleniyor..."
docker exec -i mongodb mongosh -u "$MONGO_INITDB_ROOT_USERNAME" -p "$MONGO_INITDB_ROOT_PASSWORD" --authenticationDatabase admin <<'JS'
use blogdb

db.blogCategories.insertMany([
  { name:"Java", description:"Java makaleleri", slug:"java" },
  { name:"DevOps", description:"DevOps notları", slug:"devops" }
])

const javaCat = db.blogCategories.findOne({slug:"java"})._id

db.blogs.insertMany([
  { title:"Spring Boot 3 Giriş", content:"Başlangıç rehberi", slug:"spring-boot-3-giris", categoryId: javaCat, published:true, tags:["spring","java"] },
  { title:"MongoDB Aggregation", content:"Lookup ve pipeline", slug:"mongodb-aggregation", categoryId: javaCat, published:false, tags:["mongo"] }
])
