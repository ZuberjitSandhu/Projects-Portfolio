#!/usr/bin/env bash
set -euo pipefail

# Instructor-controlled helper. Do not modify.
ROOT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"

if [ "${1-}" = "" ]; then
  "$ROOT_DIR/mvnw" -q -Dtest=PublicCalculatorTest test
else
  "$ROOT_DIR/mvnw" -q -Dtest="PublicCalculatorTest#$1" test
fi
