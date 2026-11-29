set -x
mvn release:prepare release:perform && ./tool/gh_release.sh
