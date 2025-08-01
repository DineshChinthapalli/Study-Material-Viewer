pluginManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://www.pdftron.com/downloads/android/maven") }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://www.pdftron.com/downloads/android/maven") }
    }
}

rootProject.name = "Material Viewer"
include(":app")

