# Lab: Upgrade a Java Application with GitHub Copilot Modernization

This lab upgrades the Customer Support API from Java 11 and Spring Boot 2.5.6 to Java 21 and Spring Boot 3.5.6.

## Prerequisites

- Visual Studio Code
- A GitHub account with access to GitHub Copilot
- Git
- Maven 3.9 or later
- The Java project opened as the VS Code workspace

## 1. Install the extension

1. Open **Extensions** in VS Code (`Shift+Command+X` on macOS or `Ctrl+Shift+X` on Windows/Linux).
2. Search for **GitHub Copilot modernization**.
3. Select the extension published by **Microsoft** and click **Install**.

CLI alternative:

```bash
code --install-extension vscjava.migrate-java-to-azure
```

![Install GitHub Copilot modernization](docs/images/lab/01-install-extension.png)

## 2. Open and verify the project

Open the repository folder in VS Code, then establish a clean baseline:

```bash
java -version
mvn -version
mvn clean test
git status
```

Resolve any baseline build or test failures before starting the upgrade.

## 3. Start the upgrade

1. Open the **GitHub Copilot modernization** Quickstart panel.
![Upgrade Java and Spring Boot](docs/images/lab/02-upgrade-java.png)
2. Select **Upgrade Runtime & Frameworks**.
3. Alternatively, open Copilot Chat and enter:

   ```text
   Upgrade this Java project from Java 11 to Java 21 and Spring Boot 2.5.6 to Spring Boot 3.5.x. Run tests before and after the upgrade.
   ```

4. Select the project `customer-support-api` when prompted.
5. Allow the extension to assess the project and detect the installed JDKs and Maven version.
6. Select Java **21** and Spring Boot **3.5.x** as the targets.

## 4. Review and confirm the plan

Review the generated plan before approving changes. For this repository, the plan is stored at:

```text
.github/modernize/java-upgrade/20260820110944/plan.md
```

Confirm that it includes:

- Java 11 to Java 21
- Spring Boot 2.5.6 to Spring Boot 3.5.x
- Spring Framework 5.3.x to 6.2.x
- `springdoc-openapi-ui` 1.6.15 replaced by `springdoc-openapi-starter-webmvc-ui` 2.x
- Tests before and after the upgrade

![Review the generated upgrade plan](docs/images/lab/02-review-upgrade-plan.png)

Approve the plan to let Copilot create an upgrade branch and apply the changes.

## 5. Review the upgraded files

Open `pom.xml` and verify these values:

```xml
<version>3.5.6</version>
...
<java.version>21</java.version>
...
<artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
<version>2.8.13</version>
```

![Upgraded pom.xml](docs/images/lab/03-upgraded-pom.png)

Also review all changes before accepting them:

```bash
git diff -- pom.xml README.md src
```

## 6. Validate the upgrade

Use JDK 21 for the final validation:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
java -version
mvn clean test
mvn clean package
```

Start the application:

```bash
mvn spring-boot:run
```

In another terminal, verify the API and Swagger UI:

```bash
curl -i http://localhost:8080/tickets
open http://localhost:8080/swagger-ui.html
```

Stop the application with `Ctrl+C`.

## 7. Confirm completion

Open the generated summary:

```text
.github/modernize/java-upgrade/20260820110944/summary.md
```

Verify that the Java, Spring Boot, and springdoc upgrades are marked complete and that the compile, tests, and CVE scan passed.

![Completed upgrade summary](docs/images/lab/04-upgrade-summary.png)

The upgraded project should now target Java 21, use Spring Boot 3.5.6, pass its Maven tests, and expose Swagger UI through the Springdoc 2.x starter.
