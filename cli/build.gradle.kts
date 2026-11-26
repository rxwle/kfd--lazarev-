plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

kotlin {
    jvmToolchain(25)
}

application {
    mainClass.set("analyzer.cli.MainKt")
}

dependencies {
    implementation(project(":core"))
}