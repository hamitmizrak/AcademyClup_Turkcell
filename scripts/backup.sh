#!/usr/bin/env bash
set -euo pipefail
STAMP=$(date +%F_%H%M%S)
mkdir -p backup

echo "[backup] /backup/blogdb_${STAMP}.gz oluşturuluyor..."
docker exec -i mongodb bash -lc "mkdir -p /backup && mongodump --db ${MONGO_DB_NAME:-blogdb} --gzip --archive=/backup/blogdb_${STAMP}.gz"
docker cp mongodb:/backup/blogdb_${STAMP}.gz ./backup/

echo "[backup] backup/blogdb_${STAMP}.gz hazır"
