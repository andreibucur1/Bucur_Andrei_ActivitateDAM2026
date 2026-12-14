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

rootProject.name = "Bucur_Andrei_ActivitateDAM2026"
include(":app")
include(":app:seminar2")
include(":app:seminar3")
include(":app:inplus")
include(":app:lab5")
include(":app:exercitiul_1")
include(":app:exercitiul_2")
include(":app:model_test_1")
include(":app:model_test_2")
include(":app:model_test_3")
include(":app:model_test_4")
include(":app:model_test_5")
include(":app:laborato_9")
include(":app:model_second_test_1")
include(":app:model_second_test_2")
include(":app:model_second_test_3")
include(":app:model_second_test_4")
include(":app:model_second_test_5")
include(":app:model_second_test_52")
include(":app:model_second_test_7")
