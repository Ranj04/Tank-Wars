#!/bin/sh
# Compile the game and package it, with the res/ assets, into jar/TankWars.jar.
# Needs JDK 21 (javac and jar on PATH).
set -eu
cd "$(dirname "$0")"

rm -rf out
mkdir -p out jar
javac --release 21 -d out src/*.java
jar cfm jar/TankWars.jar META-INF/MANIFEST.MF -C out . res

echo "Built jar/TankWars.jar. Run it with: java -jar jar/TankWars.jar"
