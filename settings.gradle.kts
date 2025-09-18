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

        pluginManagement {
            repositories {
                google()
                mavenCentral()
                gradlePluginPortal()
                maven(url = "https://jitpack.io") // 👈 necesario para MPAndroidChart
            }
        }

        dependencyResolutionManagement {
            repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
            repositories {
                google()
                mavenCentral()
                maven(url = "https://jitpack.io") // 👈 aquí también
            }
        }

        rootProject.name = "App_GastosPersonales"
        include(":app")

    }

}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "App_GastosPersonales"
include(":app")
