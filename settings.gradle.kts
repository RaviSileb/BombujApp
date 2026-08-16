pluginManagement {
    repositories {
        google()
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

rootProject.name = "BombujApp"

include(
    ":app",
    ":core:network",
    ":core:scraper",
    ":core:player",
    ":core:download",
    ":feature:browser",
    ":feature:player_ui"
)
