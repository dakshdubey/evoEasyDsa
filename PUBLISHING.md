# 🚀 Publishing Guide - EvoEasyDSA

To make EvoEasyDSA available to the world, follow these steps to publish it to Maven Central (via OSSRH) or GitHub Packages.

## 1. Prerequisites
- **GPG Keys**: Needed to sign your artifacts.
- **OSSRH Account**: Create an account at [Sonatype JIRA](https://issues.sonatype.org/).
- **GitHub Token**: If publishing to GitHub Packages.

## 2. Prepare `pom.xml` for Release
Ensure the following sections are correctly filled in your `pom.xml`:
- `<scm>`: Link to your repository.
- `<distributionManagement>`: Target repository URLs.
- `<build><plugins>`: GPG and Nexus Staging plugins.

## 3. Configure `settings.xml`
Add your server credentials to `~/.m2/settings.xml`:
```xml
<settings>
  <servers>
    <server>
      <id>ossrh</id>
      <username>your-username</username>
      <password>your-password</password>
    </server>
  </servers>
</settings>
```

## 4. Execute Deployment
Run the following command to sign and upload your artifacts:
```bash
mvn clean deploy -P release
```

## 5. Alternative: GitHub Packages
If you'd rather publish to your GitHub repository:
1. Update `distributionManagement` to point to `maven.pkg.github.com`.
2. Authenticate with your GitHub Personal Access Token.
3. Run `mvn deploy`.

---
**Note**: This SDK is currently in `1.0.0-SNAPSHOT` mode. Remove `-SNAPSHOT` for a stable release.
