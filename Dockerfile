# 1) Build aşaması
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests package

# 2) Runtime aşaması
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/spring-mongo-blog-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]


# docker compose ps

# Hızlı bağlantı testi (tek satır)
# mongosh "mongodb://hamit:123@localhost:27018/turkcell?authSource=turkcell" --eval "db.runCommand({connectionStatus:1})"

# 1.YOL
# mongosh "mongodb://hamit:123@localhost:27018/turkcell?authSource=turkcell"
# show collections

# 2.YOL
# 1) Direk Mongo shell aç
# docker compose exec mongodb mongosh
# 2) Ya da kullanıcı/parola ile:
# docker compose exec mongodb mongosh "mongodb://hamit:123@localhost:27017/turkcell?authSource=turkcell"
# DİKKAT: Konteyner İÇİNDEN localhost=MongoDB’nin kendisi (27017)