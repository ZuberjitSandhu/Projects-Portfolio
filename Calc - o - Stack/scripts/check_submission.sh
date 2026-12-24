#!/usr/bin/env bash
set -uo pipefail

if [[ $# -ne 0 ]]; then
  echo "Usage: bash scripts/check_submission.sh" >&2
  exit 2
fi

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
TEST_FILE="${ROOT_DIR}/src/test/java/CalculatorTest.java"

if [[ ! -f "${TEST_FILE}" ]]; then
  echo "READINESS CHECK FAILED: missing src/test/java/CalculatorTest.java." >&2
  exit 1
fi

test_count="$(grep -Ec '^[[:space:]]*@Test\b' "${TEST_FILE}" || true)"
echo "CalculatorTest @Test method count: ${test_count}"
if [[ "${test_count}" -lt 5 ]]; then
  echo "READINESS CHECK FAILED: add at least 5 meaningful @Test methods." >&2
  exit 1
fi

echo "Running all instructor-provided public tests..."
if ! "${ROOT_DIR}/mvnw" -q -Dtest=PublicCalculatorTest test; then
  echo "READINESS CHECK FAILED: compilation or a public test failed." >&2
  exit 1
fi

echo "READINESS CHECK PASSED: test-count requirement and all public tests passed."
