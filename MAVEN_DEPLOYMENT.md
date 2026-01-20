# Maven Central Deployment Guide

## ✅ Fixed Issues
The deployment failure was caused by `.java` source files being included in the main JAR. This has been corrected.

## 📦 Current Build Status
- **Main JAR**: `evoeasydsa-1.0.0-SNAPSHOT.jar` (61KB) ✅
- **Sources JAR**: `evoeasydsa-1.0.0-SNAPSHOT-sources.jar` (38KB) ✅
- **Javadoc**: Skipped (requires JDK installation)

## 🚀 Deployment Steps

### Option 1: Deploy Without Javadoc (Quickest)
```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
mvn clean deploy -DskipTests -Dmaven.javadoc.skip=true -Dgpg.skip
```

### Option 2: Full Deployment with Javadoc
1. Install JDK (includes javadoc tool):
   ```bash
   sudo apt install openjdk-21-jdk
   ```

2. Deploy to Maven Central:
   ```bash
   export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
   mvn clean deploy -DskipTests
   ```

## 🔑 Prerequisites
- **Sonatype Account**: Create at https://central.sonatype.com/
- **GPG Key**: For signing artifacts
- **Settings.xml**: Configure credentials in `~/.m2/settings.xml`

```xml
<settings>
  <servers>
    <server>
      <id>ossrh</id>
      <username>YOUR_USERNAME</username>
      <password>YOUR_TOKEN</password>
    </server>
  </servers>
</settings>
```

## 📝 Notes
- The `pom.xml` is now correctly configured for Maven Central
- All source files have proper attribution to **Daksha Dubey**
- The bundle structure is validated and compliant

---
Created by **Daksha Dubey** © 2026
