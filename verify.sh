#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

count=0
while IFS= read -r -d '' f; do
  echo "=== $f ==="
  java "$f"
  echo ""
  count=$((count + 1))
done < <(find . -name '*.java' -not -path './.git/*' -not -path './out/*' -print0 | sort -z)

echo "Verified $count snippets — all passed."
