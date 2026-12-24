#!/usr/bin/env bash
set -euo pipefail

repo_root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
test_filter="PublicGraphTraversalTest"
if [[ $# -gt 0 ]]; then
  test_filter="PublicGraphTraversalTest#$1"
fi

cd "$repo_root"
./mvnw -q -Dtest="$test_filter" test
