#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

out=$(mktemp)
trap 'rm -f "$out"' EXIT

total=0
failed=0

while IFS= read -r -d '' f; do
  total=$((total + 1))
  rel="${f#./}"
  golden="expected/${rel%.java}.out"

  if [[ -n "${GITHUB_ACTIONS:-}" ]]; then
    echo "::group::$rel"
  else
    echo "=== $rel ==="
  fi

  if java "$f" | tee "$out"; then
    if [[ ! -f "$golden" ]]; then
      echo "Missing golden file: $golden" >&2
      failed=$((failed + 1))
    elif ! diff -u "$golden" "$out"; then
      echo "Output mismatch: $rel" >&2
      failed=$((failed + 1))
    fi
  else
    echo "Runtime failure: $rel" >&2
    failed=$((failed + 1))
  fi

  if [[ -n "${GITHUB_ACTIONS:-}" ]]; then
    echo "::endgroup::"
  fi
done < <(find . -name '*.java' -not -path './.git/*' -not -path './out/*' -print0 | sort -z)

if [[ -d expected ]]; then
  while IFS= read -r -d '' g; do
    java_file="${g#expected/}"
    java_file="${java_file%.out}.java"
    if [[ ! -f "$java_file" ]]; then
      echo "Stale golden file: $g" >&2
      failed=$((failed + 1))
    fi
  done < <(find expected -name '*.out' -print0 | sort -z)
fi

if (( failed > 0 )); then
  echo "::error::$failed of $total snippets failed verification."
  if [[ -n "${GITHUB_STEP_SUMMARY:-}" ]]; then
    echo "❌ $failed of $total snippets failed verification." >> "$GITHUB_STEP_SUMMARY"
  fi
  exit 1
fi

if [[ -n "${GITHUB_ACTIONS:-}" ]]; then
  echo "::notice::Verified $total snippets — all passed."
fi
if [[ -n "${GITHUB_STEP_SUMMARY:-}" ]]; then
  echo "✅ Verified $total snippets — all passed." >> "$GITHUB_STEP_SUMMARY"
fi
echo "Verified $total snippets — all passed."
