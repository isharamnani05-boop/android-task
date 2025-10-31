// settings.gradle.kts

// This block configures where Gradle finds plugins. It must be the first block.
pluginManagement {
    repositories {
        google() {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

// This block configures where Gradle finds project dependencies.
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// Set the root project name ONCE.
rootProject.name = "My Application"

// Include your app module ONCE.
include(":app")
