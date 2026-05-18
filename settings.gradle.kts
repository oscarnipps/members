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

rootProject.name = "Members"
include(":app")
include(":feature:members")
include(":feature:favourites")
include(":feature:settings")
include(":core:network")
include(":core:database")
include(":data:members")
include(":data:favourites")
include(":data:settings")
include(":core:ui")
include(":domain:members")
