---
name: project-exclusions
description: Prevents the agent from indexing or reading heavy build and cache folders.
trigger: always-on
---

# Project Scoping Rules
To maintain performance and token efficiency, the following directories are strictly OFF-LIMITS. Do not attempt to list, read, or index them:

- **.gradle/**: Contains thousands of hashed cache files.
- **build/**: Contains compiled binaries and intermediate artifacts.
- **app/build/**: Specific module build outputs.
- **.idea/**: Internal IDE configuration files.

If a task requires checking dependencies, refer to `build.gradle.kts` or `settings.gradle.kts` instead of searching the `.gradle` folder.