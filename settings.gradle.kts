pluginManagement {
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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "RedditTechAssessment"
include(":app")
include(":core:navigation")
include(":core:network")
include(":core:resources")
include(":core:ui")
include(":data:character")
include(":data:navigation")
include(":domain:character")
include(":presentation:characters")
