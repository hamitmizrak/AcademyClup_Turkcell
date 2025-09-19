#!/usr/bin/env bash
set -euo pipefail

# .env mevcut mu?
if [ ! -f .env ]; then
  echo "[dev-up] .env bulunamadı. README'yi izleyin." >&2
  exit 1
fi

echo "[dev-up] Docker Compose başlatılıyor..."
docker compose down -v --remove-orphans || true
docker compose build --no-cache
docker compose up -d

echo "[dev-up] Servisler açılıyor..."
sleep 5

echo "[dev-up] Çalışan konteynerler:"
docker compose ps
