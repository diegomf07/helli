#!/bin/sh
set -eu

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
"$SCRIPT_DIR/test.sh"

JAVA_HOME_BIN="${JAVA_HOME:-}"
if [ -n "$JAVA_HOME_BIN" ] && [ -x "$JAVA_HOME_BIN/bin/jar" ]; then
    JAR_BIN="$JAVA_HOME_BIN/bin/jar"
elif [ -x "/opt/homebrew/Cellar/openjdk/26.0.1/libexec/openjdk.jdk/Contents/Home/bin/jar" ]; then
    JAR_BIN="/opt/homebrew/Cellar/openjdk/26.0.1/libexec/openjdk.jdk/Contents/Home/bin/jar"
else
    JAR_BIN="jar"
fi

mkdir -p target
"$JAR_BIN" --create --file target/dluxe-manager.jar --main-class com.dluxe.manager.DluxeManagerApplication -C target/classes .
