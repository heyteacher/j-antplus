#!/bin/bash

# github repository user
OWNER="heyteacher"

# repository name
REPO="j-antplus"

# get last tag (expected format: $REPO-X.Y.Z)
LAST_TAG=$(git tag | grep $REPO | sort --version-sort --field-separator=- --key=2,2 | tail -n 1)

# Get last version (expected format: X.Y.Z")
LAST_VERSION=$(echo "$LAST_TAG"| sed "s/$REPO-//g")

# version formatted for anchor in CHANGELOG.md  (expected format: XYZ)
ANCHOR_VERSION=$(echo "$LAST_VERSION" | sed "s/\.//g")

# tag date formatted for anchor in CHANGELOG.md  (expected format: YYYY-MM-DD)
ANCHOR_TAG_DATE=$(git log -1 --simplify-by-decoration --pretty="format:%as" $LAST_TAG)

# the release notes in markdown format
NOTES=$(cat <<-END
- [Changelog](https://github.com/$OWNER/$REPO/blob/master/CHANGELOG.md#$REPO-$ANCHOR_VERSION---$ANCHOR_TAG_DATE)

- [Commits](https://github.com/$OWNER/$REPO/commits/$LAST_TAG)

- [Maven Central Repository](https://central.sonatype.com/artifact/io.github.$OWNER/$REPO/$LAST_VERSION)

## Installing

- Gradle

  \`\`\`kotlin
  implementation("io.github.$OWNER:$REPO:$LAST_VERSION")
  \`\`\`

- Maven

  \`\`\`xml
  <dependency>
      <groupId>io.github.$OWNER</groupId>
      <artifactId>$REPO</artifactId>
      <version>$LAST_VERSION</version>
  </dependency>
  \`\`\`
END

)

# create the GitHub release
gh release create -R $OWNER/$REPO $LAST_TAG --notes "$NOTES"