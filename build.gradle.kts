//
//// Top-level build file where you can add configuration options common to all sub-projects/modules.
//plugins {
//    alias(libs.plugins.android.application) apply false
//    alias(libs.plugins.kotlin.android) apply false
//    alias(libs.plugins.kotlin.compose) apply false
//    id("com.android.application") version "8.1.2" apply false // Moved from the second block
//    id("org.jetbrains.kotlin.android") version "1.9.10" apply false // Moved from the second block
//    // id ("kotlin-parcelize") // You can uncomment this if needed
//}

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.parcelize) apply false // add in libs.versions.toml
}

buildscript {
    extra.set("compose_version", "1.5.4")
    extra.set("kotlin_version", "1.9.10")
}
