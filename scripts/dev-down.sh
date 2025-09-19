#!/usr/bin/env bash
set -euo pipefail

echo "[dev-down] Servisler kapatılıyor..."
docker compose down -v --remove-orphans
