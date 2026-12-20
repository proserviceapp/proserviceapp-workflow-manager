#!/usr/bin/env bash
# Runs the Maven wrapper on Windows (so localhost:5432 reaches Windows Postgres).
# Usage: ./winmvn.sh test | ./winmvn.sh clean package | ./winmvn.sh spring-boot:run
cd "$(dirname "$0")" || exit 1
WINDIR="$(wslpath -w "$PWD")"
cmd.exe /c "cd /d $WINDIR && mvnw.cmd $*"
