#!/usr/bin/env sh
# ----------------------------------------------------------------------------
# Maven Wrapper
# ----------------------------------------------------------------------------

PRG="$0"
while [ -h "$PRG" ]; do
  ls=$(ls -ld "$PRG")
  link=$(expr "$ls" : '.*-> \(.*\)$')
  if expr "$link" : '/.*' > /dev/null; then
    PRG="$link"
  else
    PRG=$(dirname "$PRG")"/"$link"
  fi
done

SAVED="$(pwd)"
cd "$(dirname "$PRG")"/.
MAVEN_PROJECTBASEDIR="$(pwd -P)"
cd "$SAVED"

if [ -z "$MAVEN_HOME" ] && [ -z "$M2_HOME" ]; then
  MAVEN_WRAPPER_DIR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper"
  MAVEN_WRAPPER_JAR="$MAVEN_WRAPPER_DIR/maven-wrapper.jar"
  if [ ! -f "$MAVEN_WRAPPER_JAR" ]; then
    echo "Maven Wrapper JAR missing. Please add .mvn/wrapper/maven-wrapper.jar." >&2
    exit 1
  fi
  exec java -Dmaven.multiModuleProjectDirectory="$MAVEN_PROJECTBASEDIR" -cp "$MAVEN_WRAPPER_JAR" org.apache.maven.wrapper.MavenWrapperMain "$@"
else
  if [ ! -z "$MAVEN_HOME" ]; then
    MVN_CMD="$MAVEN_HOME/bin/mvn"
  else
    MVN_CMD="$M2_HOME/bin/mvn"
  fi
  exec "$MVN_CMD" "$@"
fi
