# Spring Boot + MongoDB + Docker — Blog & BlogCategory
## Mongodb database ve collections isimleri

```bash
🟢 Genel İsimlendirme Kuralları
1️⃣ Veritabanı (database) İsimlendirme
•	Küçük harf kullanımı tercih edilir:
Ör: turkcell, company, blogsystem
•	Alt çizgi (_) veya kısa çizgi (-) genellikle kullanılmaz.
(Ama teknik olarak alt çizgi kullanılabilir.)
•	Boşluk kullanılmaz.
•	Başında rakam olmamalı.
•	Uzunluk sınırı: 64 karakteri geçmemeli.
Örnekler:
•	Doğru: turkcell, akademiportal
•	Yanlış: Turkcell DB, 123blog, turkcell-portal
________________________________________


2️⃣ Koleksiyon (collection) İsimlendirme
•	Küçük harf ve çoğul isim kullanımı önerilir:
Ör: blogs, users, categories, orders
•	CamelCase veya snake_case da kullanılabilir:
Ör: blogPosts, user_comments, orderDetails
•	Boşluk kullanılmaz, özel karakterlerden kaçınılır.
•	Başında “system.” ile başlamamalı (bu sistem koleksiyonları için ayrılmıştır!)
•	Uzunluk sınırı: 120 bayt (karakter değil, Türkçe karaktere dikkat!)
•	Kısa ve anlaşılır isimler kullan.
Örnekler:
•	Doğru: blog, blogcategory, users, audit_logs
•	Yanlış: blog posts, system.backup, users-data, users123456789012345678901234567890... (çok uzun)
________________________________________
🔵 En İyi Uygulamalar (Best Practice)
1.	Anlamlı ve tekil/çoğul seçimini net yap:
o	Tekil (blog) veya çoğul (blogs) standartlaştır. Genelde çoğul tercih edilir.
2.	Küçük harf kullan, karışıklığı önler.
3.	API ile uyumlu isimler seç:
Örn: /api/blogs → koleksiyon: blogs
4.	Karmaşık karakterlerden ve Türkçe karakterlerden (ç, ı, ğ, ö, ş, ü) kaçın!
5.	Uzun isimlerden kaçın, 2-3 kelimeyi geçmesin.
________________________________________


⚠️ Teknik Sınırlamalar
•	Koleksiyon ismi boş olamaz.
•	120 bayt’ı geçemez.
•	system. ile başlamaz.
•	$ karakteri içeremez.
•	Boşluk ve nokta (.) içermez.
________________________________________
✅ Örnekler
Doğru İsim	Yanlış İsim	Neden Yanlış?
blogs	blog posts	Boşluk içeriyor
blogcategory	blogCategory	Tutarsız stil
audit_logs	audit logs	Boşluk içeriyor
users	users$	$ karakteri içeriyor
comments	system.comments	system. ile başlıyor
ekitaplar	ekitapları	Türkçe harf içeriyor
________________________________________
💡 Kısa Tavsiye:
•	Küçük harf + çoğul + alt çizgi kullan (örn: audit_logs)
•	Tutarlı ol, her koleksiyonda aynı isimlendirme yapısını koru.
•	İsimlendirmede İngilizce terimleri kullan, evrensellik için avantajdır.

```

## Mongo version

```bash
$ mongosh
$ exit veya quit()  ==> MongoDB Shell’den Çıkış Komutu
$ mongosh --help
$ mongosh --version
$
$ net start mongoDB
$ net stop mongodb
$ net query mongodb
$
$ mongosh
$ mongosh --port 27017
$
$ netstat -aon | findstr :27017
$ taskkill /PID PID_NUMBER /F

```

---

## 🟢 MongoDB’de Admin Rolü Vermek (ve Sonuçları)

```sh
1️⃣ Admin Rolü Nedir?
•	MongoDB’de admin veya userAdminAnyDatabase, root gibi roller,
kullanıcıya tüm veritabanları üzerinde çok geniş yetkiler verir.
•	Özellikle root ve userAdminAnyDatabase:
o	Kullanıcı, her DB'de koleksiyon oluşturabilir, silebilir, user ekleyip silebilir, index atayabilir,
o	Kısacası tam yönetici yetkisine sahip olur!

```

---

## Database oluştur, Belli Datadabase Kullanıcı Yetkilendirme

```bash

$ mongosh
$ use turkcell
$ Sadece turkcell databaseinde yetkilendirme verdim
$ db.createUser({
  user: "hamit",
  pwd: "123",
  roles:[{role:"dbOwner",db:"turkcell"}]
})

$ db.getUsers()
$ mongosh "mongodb://hamit:123@localhost:27017/turkcell"

```

---

## BÜTÜN MongoDB sunucusunda, tüm projede, tüm veritabanlarında) full (süper) yönetici yetkisine sahip olur!

```bash

$ mongosh
$ use admin
$ Tüm  databaseinde yetkilendirme verdim
$ db.createUser({
  user: "hamit",
  pwd: "123",
  roles:[{role:"root",db:"admin"}]
})

$ db.getUsers()
$ mongosh --username hamit --password 123 --authenticationDatabase turkcell


Not:
root rolü, tüm admin yetkilerini içerir.
Eğer sadece user yönetimi (kullanıcı ekleme/silme) istersen:
{ role: "userAdminAnyDatabase", db: "admin" } kullanabilirsin.

```

---

## Database Komutları

```bash
$ mongosh
$ use turkcell
$ show dbs           ==> Bütün database listelesin
$ db                 ==> Sadece çalıştığım database ismini verdim
$ db.dropDatabase()  ==> Database sil
$ db.stats()         ==> Database genel istatiksel yapısını bize gösterir.
$ db.version()       ==> Bağlanılan MongoDB versiyonun ekran yazısn (8.0.13)
$ db.getUsers()      ==> Database içindeki kullanıcıları bana versin
$ db.adminCommand({listDatabases:1})    ==> Veritabanların detaylı bilgilendirimesi içindeki
$ db.getRoles({showBuiltinRoles:true})  ==> Sunucudaki tüm veri tabanı rollerin listesini
$ db.getMongo()           ==> Veri tabanı Bağlantı Bilgisini Göster
mongodb://127.0.0.1:27017/?directConnection=true&serverSelectionTimeoutMS=2000&appName=mongosh+2.5.8
$ db.serverStatus()       ==> Sunucunu genel durumu, memory,disk, ve bir çok istatistiği
$ db.getCollectionInfos()  ==> Veritabanındaki tüm koleksiyonların isim ve tip bilgisin dönder
$ db.getSiblingDB("admin").system.users.find().pretty();  ==>  Tüm veri tabanlarındaki tüm kullancııların lsitesi(admin yetkisi ver)

$ db.runCommand({ komutAdi: parametre })  ==> Her türlü özel/ileri seviye veritabanı komutunu manuel çalıştırmanı sağlar.
db.runCommand({ dbStats: 1 })  ==> Veritabanı hakkında istatistik almak
db.runCommand({ listIndexes: "blog" })  ==> Koleksiyonun indexlerini görmek
db.runCommand({ connectionStatus: 1 }) ==> Mevcut bağlantıdaki kullanıcıyı görmek
db.adminCommand({ listDatabases: 1 })   ==> Bütün veritabanlarını detaylı listelemek
db.runCommand({ buildInfo: 1 })  ==> MongoDB versiyonunu öğrenmek

$ db.getCollectionNames().forEach(function(coll){
  printjson(db.getCollection(coll).stats())
})    ==>  Aktif veritabanında tüm koleksiyonların boyutlarını, belge sayılarını detaylı gör

$ db.getSiblingDB("admin").system.users.find().pretty() ==> Sunucudaki tüm kullanıcıları ve rollerini detaylıca listeler.


$ db.adminCommand("listDatabases").databases.map(x => x.name)  ==>  Basit dizi olarak sadece isimleri döndürür.
$ db.runCommand({ connectionStatus: 1 }) ==> Şu anki bağlantıdaki kullanıcı ve rollerini gösterir.
$ db.isMaster()   ==> Bir veritabanının readonly olup olmadığını (salt okunur mod) kontrol et
$ db.system.indexes.find().pretty() ==> Tüm indexlerin dökümünü verir.
$ db.getCollectionInfos().forEach(function(ci){
  print(ci.name + " - type: " + ci.type + ", options: " + JSON.stringify(ci.options))
})  ==> Koleksiyon tiplerini, özel ayarlarını, capped olup olmadığını vs. listeler.
$ rs.status()  ==> Sadece replica set kuruluysa, hangi node primary/secondary gibi bilgileri verir.

$ db.serverCmdLineOpts().parsed.systemLog  ==> MongoDB'nin kullandığı log dosyasının tam yolunu gösterir.
```

---

## Database Collections(Tablolar)

```bash
$ mongosh
$ use turkcell

$ db.createCollection("blogcategory")
$ db.createCollection("blog")

$ show collections            ==> Bütün tabloları listelesin
$ db.getCollectionNames()     ==> Koleksiyonların isimlerini bir dizi olarak ver
$ db.blog.drop()              ==>  db.koleksiyon_adi.drop() => Koleksiyonlar silmek
$ db.getCollectionNames().forEach(function(c) { db[c].drop(); }) ==> Sadece blog ve blogcategory koleksiyonlarını topluca siler.

$ db.koleksiyon_adi.find()  ==> Koleksiyon içindeki tüm dokümanları (verileri) listeler.
$ db.koleksiyon_adi.find().limit(10) ==> Koleksiyondaki ilk 10 dokümanı listeler.
$ db.koleksiyon_adi.find().sort({ alan: 1 })    // Artan (ASC) Koleksiyonda Belirli Alanlara Göre Sıralama
$ db.koleksiyon_adi.find().sort({ alan: -1 })    // Artan (DESC) Koleksiyonda Belirli Alanlara Göre Sıralama
$ db.koleksiyon_adi.find().sort({ _id: -1 }).limit(5) ==> Son eklenen 5 kaydı listeler.
$ db.koleksiyon_adi.find({ alan: "deger" }).explain("executionStats")  ==> Sorgunun nasıl çalıştığı, kaç kayıt tarandığı, index kullanımı vb. analiz edilir.

$ db.koleksiyon_adi.distinct("alan")  ==> Belirli bir alanın tekrar etmeyen (unique) değerlerini döndürür.

$ db.koleksiyon_adi.insertOne({ alan: "deger" })  ==> Koleksiyona tek bir doküman ekler.
$ db.koleksiyon_adi.insertMany([{ alan: "deger1" }, { alan: "deger2" }])  ==> Koleksiyona birden fazla doküman ekler.
$ db.koleksiyon_adi.deleteOne({ alan: "deger" })  ==> Eşleşen ilk dokümanı siler.
$ db.koleksiyon_adi.deleteMany({ alan: "deger" })  ==> Eşleşen tüm dokümanları siler.

$ db.koleksiyon_adi.updateOne(
  { alan: "deger" },
  { $set: { alan: "yeni_deger" } }
)   ==>  Koleksiyon Verilerini Güncelle


$ db.koleksiyon_adi.updateMany(
  { alan: "deger" },
  { $set: { alan: "yeni_deger" } }
)  ==> Eşleşen tüm dokümanları günceller.


$ db.koleksiyon_adi.stats()  ==> Koleksiyonun Detaylı İstatistiklerini Gör
$ db.koleksiyon_adi.getIndexes() ==>  Koleksiyon üzerindeki tüm indexleri (ve primary key'i) listeler.
$ db.getCollectionNames().includes("koleksiyon_adi") ==> Koleksiyonun var olup olmadığını kontrol eder (Boolean döner).
$ db.koleksiyon_adi.countDocuments()  ==>  Koleksiyon içindeki toplam belge (kayıt) sayısını verir.
$ db.getCollectionInfos({ name: "koleksiyon_adi" }) ==> Bir Koleksiyonun Tipini ve Ayarlarını Görmek


$ db.koleksiyon_adi.aggregate([
  { $project: { arrayofkeyvalue: { $objectToArray: "$$ROOT" } } },
  { $unwind: "$arrayofkeyvalue" },
  { $group: { _id: null, fields: { $addToSet: "$arrayofkeyvalue.k" } } }
])  ==> Tüm farklı alan isimlerini bulur.


```
---





Bu örnek projede **Blog (N)** ile **BlogCategory (1)** arasında MongoDB üzerinde `categoryId` alanı üzerinden ilişki kurulmuştur.
Spring Data MongoDB **IRepository** (MongoRepository) sorguları, türetilmiş metotlar, `@Query` ve `@Aggregation` ( `$lookup` ile join benzeri) örnekleri yer alır.

## Hızlı Başlangıç (Docker Compose)
```bash
docker compose up -d --build
# Uygulama: http://localhost:8080
# MongoDB:  mongodb://root:root@localhost:27017/blogdb?authSource=admin
```
İlk açılışta `docker/init-mongo.js` otomatik çalışır; koleksiyonları, indeksleri ve örnek veriyi oluşturur.

## Yerel Çalıştırma (Docker olmadan)
```bash
# MongoDB çalışsın (localhost:27017)
export MONGODB_URI="mongodb://root:root@localhost:27017/blogdb?authSource=admin"
./mvnw spring-boot:run
```

## Önemli Endpointler
- `POST /api/categories` — Kategori oluştur
- `PUT /api/categories/{id}` — Kategori güncelle
- `DELETE /api/categories/{id}` — Kategori sil
- `GET /api/categories/active` — Aktif kategoriler
- `GET /api/categories/slug/{slug}` — Slug ile getir
- `GET /api/categories/search?q=java` — İsimde arama (regex, case-insensitive)

- `POST /api/blogs` — Blog oluştur
- `PUT /api/blogs/{id}` — Blog güncelle
- `DELETE /api/blogs/{id}` — Blog sil
- `GET /api/blogs/published?page=0&size=10` — Yayında olanlar (sayfalı)
- `GET /api/blogs/published-with-category?page=0&size=10` — Yayında olanlar **JOIN** ile kategori alanları dahil
- `GET /api/blogs/by-category/{categoryId}?page=0&size=10` — Kategoriye göre (sayfalı)
- `GET /api/blogs/by-category-with-join/{categoryId}?page=0&size=10` — Kategoriye göre **JOIN** ile
- `GET /api/blogs/search?q=boot&page=0&size=10` — Başlığa göre regex arama

## İlişki Modeli
- `Blog.categoryId` : `BlogCategory._id` değerini string olarak taşır.
- JOIN ihtiyacında Spring Data `@Aggregation` ile `$lookup` kullanılır (örnek: `BlogRepository#findPublishedWithCategory`).

## Örnek cURL
```bash
# Aktif kategoriler
curl http://localhost:8080/api/categories/active

# Kategori oluştur
curl -X POST http://localhost:8080/api/categories   -H "Content-Type: application/json"   -d '{ "name": "DevOps", "slug": "devops", "description": "Ops", "isActive": true }'

# Kategori slug ile getir
curl http://localhost:8080/api/categories/slug/java

# Blog oluştur (categoryId alanına ilgili kategori _id değerini yazın)
curl -X POST http://localhost:8080/api/blogs   -H "Content-Type: application/json"   -d '{ "title": "Yeni Yazı", "content": "..." , "categoryId": "<categoryId>", "published": true }'

# Yayındaki blogları kategori alanları ile birlikte getir (JOIN)
curl "http://localhost:8080/api/blogs/published-with-category?page=0&size=5"
```

## Notlar
- `application.yml` içinde `spring.data.mongodb.uri` değeri `MONGODB_URI` env değişkeninden de alınır.
- `auto-index-creation: true` sayesinde `@Indexed(unique = true)` sahaları için indeksler otomatik oluşur (prod ortamında migration aracını tercih edebilirsiniz).
- Slug üretimi için `SlugUtil` eklenmiştir. Boş gönderirseniz başlıktan/isimden üretir.
- Transaksiyon ihtiyacı varsa MongoDB’yi tek düğümlü replica set olarak başlatın (Compose’da bu örneğe eklenmedi).

## Lisans
MIT