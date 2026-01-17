pluginManagement {
    repositories {
        // Ganti semua blok maven nexus dengan shortcut repository standar
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // Ganti semua blok maven nexus dengan shortcut repository standar
        google()
        mavenCentral()
    }
}

rootProject.name = "webservices"
include(":app")