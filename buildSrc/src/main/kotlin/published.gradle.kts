import org.jetbrains.dokka.gradle.DokkaTaskPartial

plugins {
  id("org.jetbrains.dokka")
  id("com.netflix.nebula.maven-publish")
  id("com.netflix.nebula.source-jar")
  signing
}

publishing {
  repositories {
    maven {
      name = "nexus"
      url = uri("https://oss.sonatype.org/service/local/staging/deploy/maven2/")
      credentials {
        username = findProperty("ossrhToken") as String
        password = findProperty("ossrhTokenPassword") as String
      }
    }
  }

  publications {
    getByName<MavenPublication>("nebula") {
      pom {
        description.set("An assertion library for Kotlin (gg.ole.strikt fork of io.strikt)")
        url.set("https://github.com/ogolberg/strikt")
        licenses {
          license {
            name.set("The Apache License, Version 2.0")
            url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
          }
        }
        developers {
          // Maintainer of this fork.
          developer {
            id.set("ogolberg")
            name.set("Oleg Golberg")
            url.set("https://github.com/ogolberg")
            roles.set(listOf("Fork maintainer"))
          }
          // Original author of Strikt (https://github.com/robfletcher/strikt).
          developer {
            id.set("robfletcher")
            name.set("Rob Fletcher")
            url.set("https://github.com/robfletcher")
            roles.set(listOf("Original author"))
          }
        }
        inceptionYear.set("2017")
        scm {
          connection.set("scm:git:git://github.com/ogolberg/strikt.git")
          developerConnection.set("scm:git:ssh://github.com/ogolberg/strikt.git")
          url.set("https://github.com/ogolberg/strikt/")
        }
        issueManagement {
          system.set("GitHub Issues")
          url.set("https://github.com/ogolberg/strikt/issues")
        }
      }
    }
  }
}

signing {
  val signingKey = findProperty("signingKey") as String?
  val signingPassword = findProperty("signingPassword") as String?
  useInMemoryPgpKeys(signingKey, signingPassword)
  sign(publishing.publications["nebula"])
}

plugins.withId("kotlin") {
  tasks.withType<Javadoc> {
    enabled = false
  }

  tasks.withType<DokkaTaskPartial>().configureEach {
    dokkaSourceSets {
      configureEach {
        jdkVersion.set(11)
      }
    }
  }

  val dokkaJar = task<Jar>("dokkaJar") {
    group = "build"
    description = "Assembles Javadoc jar from Dokka API docs"
    archiveClassifier.set("javadoc")
    from(tasks.dokkaHtml)
  }

  publishing {
    publications {
      getByName<MavenPublication>("nebula") {
        artifact(dokkaJar)
      }
    }
  }
}
