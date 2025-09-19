#!/usr/bin/env bash
set -euo pipefail

echo "[logs] app & mongodb loglarını takip ediyorum (Ctrl+C ile çık)"
docker compose logs -f --tail=200
