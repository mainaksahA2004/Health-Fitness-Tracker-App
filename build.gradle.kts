// Top-level build file

plugins {
    id("com.android.application") version "9.3.1" apply false
    //noinspection GradleDependency
    id("com.google.gms.google-services") version "4.4.3" apply false
}

tasks.register<Delete>("clean") {
    description = ""
    delete(rootProject.layout.buildDirectory)
}
