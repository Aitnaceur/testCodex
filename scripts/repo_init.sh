#!/usr/bin/env bash
set -euo pipefail
: "${GIT_REMOTE_URL:?Please set GIT_REMOTE_URL (e.g., git@github.com:USER/REPO.git)}"

# Initialize repo if needed
if [ ! -d .git ]; then
  git init
fi

# Basic identity (optional, remove if you prefer global config)
git config user.name "${GIT_USER_NAME:-Your Name}"
git config user.email "${GIT_USER_EMAIL:-you@example.com}"

# .gitignore
if [ ! -f .gitignore ]; then
  cat > .gitignore <<'EOG'
# Maven / Java
target/
!.mvn/wrapper/maven-wrapper.jar
.mvn/wrapper/maven-wrapper.jar
.mvn/wrapper/maven-wrapper.properties
pom.xml.tag
pom.xml.releaseBackup
pom.xml.versionsBackup
pom.xml.next
release.properties

# IDE
.idea/
*.iml
.vscode/

# OS
.DS_Store

# Logs
*.log
EOG
fi

# First commit
git add .
git commit -m "chore: initial Spring Security TP project"

# Remote & push
git remote remove origin 2>/dev/null || true
git remote add origin "$GIT_REMOTE_URL"
git branch -M main
git push -u origin main
