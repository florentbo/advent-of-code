#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

if [[ $# -ne 2 || ! $1 =~ ^[0-9]{4}$ || ! $2 =~ ^(0?[1-9]|1[0-9]|2[0-5])$ ]] ||
   (( 10#$1 < 2015 )); then
  echo "usage: $0 <year (2015 or later)> <day (1-25)>" >&2
  exit 1
fi

mvn -q compile exec:java@fetch-codes -Dexec.args="$1 $2"
