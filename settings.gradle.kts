pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "FanEngagement"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":app")
include(":core:data")
include(":core:network")
include(":core:permissions")
include(":core:domain")
include(":core:presentation:design_system")
include(":core:presentation:navigation")
include(":core:presentation:resources")
include(":core:presentation:ui")
include(":features:home:data")
include(":features:home:domain")
include(":features:home:presentation")
include(":features:auth:data")
include(":features:auth:domain")
include(":features:auth:presentation")
include(":features:personalized_recommendations:data")
include(":features:personalized_recommendations:domain")
include(":features:personalized_recommendations:presentation")
include(":features:adapted_content:data")
include(":features:adapted_content:domain")
include(":features:adapted_content:presentation")
