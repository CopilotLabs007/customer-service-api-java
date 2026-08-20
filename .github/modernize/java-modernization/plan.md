# Customer Support API — Java Modernization Plan

**Project:** customer-support-api
**Language:** Java (Maven)
**Current state:** Java 11, Spring Boot 2.5.6
**Source assessment:** `report-20260820163327`

## Overview

This plan modernizes the `customer-support-api` application by upgrading its Java runtime and Spring stack to currently supported versions. It is derived from the three selected assessment categories below. Tasks are ordered by dependency: the Java runtime is upgraded first (a prerequisite for Spring Boot 3.x), followed by the Spring Framework, and finally Spring Boot.

## Selected Categories

| Category | Issue | Solution | kbId |
| --- | --- | --- | --- |
| Java Version Upgrade | Java Version is not the latest LTS | Upgrade Java Version | `java-version-upgrade` |
| Framework Upgrade (Spring Framework) | Spring Framework Version Has Reached the End of OSS Support | Upgrade Spring Framework Version | `spring-framework-upgrade` |
| Framework Upgrade (Spring Boot) | Spring Boot Version Has Reached the End of OSS Support | Upgrade Spring Boot Version | `spring-boot-upgrade` |

## Tasks

### Phase 1 — Runtime Upgrade

#### 001 — Upgrade Java Version
- **Type:** upgrade
- **Requirements:** Upgrade from Java 11 to the latest LTS Java version for the newest language features, performance improvements, security enhancements, and extended support. Update the `java.version` property in `pom.xml` (line 22).
- **Success criteria:** Build passes, unit tests pass.

### Phase 2 — Framework Upgrade

#### 002 — Upgrade Spring Framework Version
- **Type:** upgrade
- **Requirements:** Upgrade the Spring Framework (end of OSS support, `pom.xml` line 28) to a supported release. Resolve any breaking changes.
- **Success criteria:** Build passes, unit tests pass.

#### 003 — Upgrade Spring Boot Version
- **Type:** upgrade
- **Requirements:** Upgrade Spring Boot from 2.5.6 (`pom.xml` lines 28 and 39) to a supported Spring Boot 3.x release. Update the parent version, migrate deprecated/removed APIs, and update dependent starters including `springdoc-openapi`.
- **Success criteria:** Build passes, unit tests pass.

## Execution Notes

- Tasks are dependency-ordered. Spring Boot 3.x requires Java 17+, so the Java upgrade (001) precedes the framework upgrades.
- Each task must leave the project in a buildable state with passing unit tests before proceeding to the next.
