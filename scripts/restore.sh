#!/usr/bin/env bash
set -euo pipefail
FILE=${1:-}
if [ -z "$FILE" ]; then
  echo "Kullanım: scripts/restore.sh backup/blogdb_YYYY-MM-DD_HHMMSS.gz" >&2
  exit 1
fi

echo "[restore] $FILE geri yükleniyor..."
docker cp "$FILE" mongodb:/backup/restore.gz

docker exec -i mongodb bash -lc "mongorestore --drop --gzip --archive=/backup/restore.gz"

echo "[restore] tamam"
