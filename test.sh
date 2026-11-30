#!/bin/sh
set -eu
cd "$(dirname "$0")"
sh build.sh
mkdir -p build/tests
javac --release 17 -encoding UTF-8 -cp build/classes -d build/tests tests/story/ModelTest.java
java -cp build/classes:build/tests story.ModelTest
