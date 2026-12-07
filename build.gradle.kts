import org.jetbrains.kotlin.gradle.dsl.abi.ExperimentalAbiValidation

plugins {
    alias(libs.plugins.kotlin.jvm)
    // TODO add once plugin supports Ktlint 2.0+
    // https://github.com/JLLeitschuh/ktlint-gradle/issues/1151
    // alias(libs.plugins.ktlint)
    alias(libs.plugins.mavenPublish)
    id("java-gradle-plugin")
    id("dev.mmauro.gitver") version "0.2.0"
}

group = "dev.mmauro"
version = gitver.currentVersion.get()

repositories {
    mavenCentral()
}

gradlePlugin {
    plugins {
        create("giver") {
            id = "dev.mmauro.gitver"
            implementationClass = "dev.mmauro.gitver.GitVerPlugin"
            displayName = "GitVer Plugin"
            description = "Provides semantic version information from Git tags"
        }
    }
}

dependencies {
    api(libs.semver)

    testImplementation(libs.kotest.runner.junit6)
    testImplementation(libs.kotest.property)
}

kotlin {
    jvmToolchain(21)
    compilerOptions {
        allWarningsAsErrors = true
    }
    @OptIn(ExperimentalAbiValidation::class)
    abiValidation()
    explicitApi()
}

tasks.test {
    useJUnitPlatform()
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    coordinates("dev.mmauro", project.name, project.version.toString())

    pom {
        name = "gitver"
        description = "A tiny Gradle plugin for Git tags based semantic versioning."
        inceptionYear = "2026"
        url = "https://github.com/MMauro94/gitver/"
        licenses {
            license {
                name = "GNU General Public License v3.0"
                url = "https://www.gnu.org/licenses/gpl-3.0.html"
                distribution = "https://www.gnu.org/licenses/gpl-3.0.html"
            }
        }
        developers {
            developer {
                id = "MMauro94"
                name = "Mauro Molin"
                email = "molin.mauro@gmail.com"
                url = "https://github.com/MMauro94"
                organization = "Mauro94"
                organizationUrl = "https://github.com/Mauro94"
            }
        }
        scm {
            url = "https://github.com/MMauro94/gitver"
            connection = "scm:git:git://github.com/MMauro94/gitver.git"
            developerConnection = "scm:git:ssh://github.com:MMauro94/gitver.git"
        }
    }
}
