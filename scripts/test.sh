#!/bin/sh
set -eu

JAVA_BIN="${JAVA_HOME:-}"
if [ -n "$JAVA_BIN" ] && [ -x "$JAVA_BIN/bin/java" ]; then
    JAVA_BIN="$JAVA_BIN/bin/java"
elif [ -x "/opt/homebrew/Cellar/openjdk/26.0.1/libexec/openjdk.jdk/Contents/Home/bin/java" ]; then
    JAVA_BIN="/opt/homebrew/Cellar/openjdk/26.0.1/libexec/openjdk.jdk/Contents/Home/bin/java"
else
    JAVA_BIN="java"
fi

mvn test-compile
"$JAVA_BIN" -ea -cp target/classes:target/test-classes com.dluxe.manager.TestRunner
