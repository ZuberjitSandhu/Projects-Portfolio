#!/usr/bin/env bash
set -euo pipefail

repo_root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
student_tests="$repo_root/src/test/java/edu/cpp/cs2400/project3/GraphTraversalTest.java"

test_count=$(grep -Ec '^[[:space:]]*@Test([[:space:]]|$|\()' "$student_tests" || true)
if (( test_count < 8 )); then
  echo "ERROR: GraphTraversalTest.java contains $test_count active @Test methods; at least 8 are required." >&2
  exit 1
fi

if grep -R -E -n 'TODO: (breadth-first|depth-first|Add vertices|Add every directed edge|Build the assignment graph)' \
  "$repo_root/src/main/java" >/dev/null 2>&1; then
  echo "WARNING: Required-source TODO markers remain. Review them before submission." >&2
fi

cd "$repo_root"
./mvnw -q test
echo "Submission readiness check passed."
