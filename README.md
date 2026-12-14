
# Strikt (`gg.ole.strikt` fork)

> [!IMPORTANT]
> **This repository is a fork of [robfletcher/strikt](https://github.com/robfletcher/strikt), not the original project.**
> Strikt was created by [Rob Fletcher](https://github.com/robfletcher); this fork is maintained independently by [Oleg Golberg](https://github.com/ogolberg) and is not affiliated with or endorsed by the original author.

## About this fork

| | Original | This fork |
|---|---|---|
| Repository | [robfletcher/strikt](https://github.com/robfletcher/strikt) | [ogolberg/strikt](https://github.com/ogolberg/strikt) |
| Author / maintainer | [Rob Fletcher](https://github.com/robfletcher) | [Oleg Golberg](https://github.com/ogolberg) |
| Maven group | `io.strikt` | `gg.ole.strikt` |
| Kotlin packages | `strikt.*` | `strikt.*` (unchanged) |
| Documentation | [strikt.io](https://strikt.io/) | uses the upstream docs |
| Issues | [robfletcher/strikt/issues](https://github.com/robfletcher/strikt/issues) | [ogolberg/strikt/issues](https://github.com/ogolberg/strikt/issues) |

All credit for the design of Strikt goes to Rob and the [original contributors](https://github.com/robfletcher/strikt/graphs/contributors).
If you are looking for the original library, use the `io.strikt` artifacts from the upstream repository.

## What is Strikt?

Strikt is an assertion library for Kotlin intended for use with a test runner such as [JUnit](https://junit.org/junit5/), [Minutest](https://github.com/dmcg/minutest), [Spek](http://spekframework.org/), or [KotlinTest](https://github.com/kotlintest/kotlintest).

Strikt uses a fluent assertion style similar to [AssertJ](https://assertj.github.io/doc/) but leverages Kotlin's type system and extension functions rather than needing a complex hierarchy of assertion builder classes.

Strikt is under development, but 100% usable.
The API may change until a version 1.0 is released.
Any suggestions, [issue reports](https://github.com/ogolberg/strikt/issues), [contributions](https://github.com/ogolberg/strikt/pulls), or feedback on this fork are very welcome.
Please do not report problems with `gg.ole.strikt` artifacts to the original project.

## Installation

This fork is available from Maven Central under the `gg.ole.strikt` group.
The Kotlin packages are unchanged (`strikt.api`, `strikt.assertions`, ...), so migrating from the original `io.strikt` artifacts only requires changing the dependency coordinates.
Do not put both `io.strikt` and `gg.ole.strikt` artifacts on the same classpath.

```kotlin
repositories {
  mavenCentral()
}

dependencies {
  testImplementation("gg.ole.strikt:strikt-core:<version>")
}
```

See the button below or [releases/latest](https://github.com/ogolberg/strikt/releases/latest) for the current version number.

## Additional Libraries

Strikt has the following additional libraries:

* `strikt-arrow` -- supports data types from the [Arrow](https://arrow-kt.io/) functional programming library.
* `strikt-jackson` -- supports the Jackson JSON library.
* `strikt-jvm` -- supports types from the Java SDK.
* `strikt-mockk` -- supports types from the [MockK](https://mockk.io/) library.
* `strikt-protobuf` -- supports Protobuf / gRPC.
* `strikt-spring` -- supports the Spring Framework.

Versions are synchronized with the core Strikt library.

To install additional libraries include dependencies in your Gradle build.
For example:

```kotlin
dependencies {
  testImplementation("gg.ole.strikt:strikt-jvm:<version>")
}
```

## Bill of Materials

Strikt supplies a BOM that is useful for aligning versions when using more than one Strikt module.

```kotlin
dependencies {
  // BOM dependency
  testImplementation(platform("gg.ole.strikt:strikt-bom:<version>"))

  // Versions can be omitted as they are supplied by the BOM
  testImplementation("gg.ole.strikt:strikt-jackson")
  testImplementation("gg.ole.strikt:strikt-jvm")
  testImplementation("gg.ole.strikt:strikt-spring")
}
```

## Using Strikt

The API is the same as the original Strikt, so the [upstream project documentation](https://strikt.io/) and [API docs](https://strikt.io/modules/core/) apply.
Remember to substitute the `gg.ole.strikt` group for `io.strikt` in any dependency coordinates shown there.

## Credits

Strikt was written by [Rob Fletcher](https://github.com/robfletcher) and its [contributors](https://github.com/robfletcher/strikt/graphs/contributors).
The original repository is [robfletcher/strikt](https://github.com/robfletcher/strikt).
Like the original, this fork is licensed under the [Apache License v2.0](LICENSE).

![Maven Central](https://img.shields.io/maven-central/v/gg.ole.strikt/strikt-bom?style=for-the-badge)
[![GitHub Release Date](https://img.shields.io/github/release-date/ogolberg/strikt.svg?style=for-the-badge)](https://github.com/ogolberg/strikt/)
[![license](https://img.shields.io/github/license/ogolberg/strikt.svg?style=for-the-badge&logo=Apache)](https://www.apache.org/licenses/LICENSE-2.0.html)
[![GitHub issues](https://img.shields.io/github/issues/ogolberg/strikt.svg?style=for-the-badge&logo=Github)](https://github.com/ogolberg/strikt/issues)
![GitHub Workflow Status (branch)](https://img.shields.io/github/actions/workflow/status/ogolberg/strikt/ci.yml?branch=main&style=for-the-badge)
![GitHub top language](https://img.shields.io/github/languages/top/ogolberg/strikt.svg?style=for-the-badge&logo=Kotlin&logoColor=white)
