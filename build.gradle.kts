plugins {
    java
    id("org.jetbrains.intellij.platform") version "2.10.5"
}
group = "es.dam.advent"
version = "1.0.0"
repositories {
    mavenCentral()
    intellijPlatform { defaultRepositories() }
}
dependencies {
    intellijPlatform {
        local(providers.gradleProperty("ideaPath").get())
    }
}
java { toolchain { languageVersion.set(JavaLanguageVersion.of(25)) } }
intellijPlatform {
    pluginConfiguration {
        ideaVersion { sinceBuild = "262"; untilBuild = "262.*" }
    }
}
