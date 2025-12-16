// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// Gradle 빌드 스크립트 클래스패스에서 사용되는 javapoet 버전을
// 최신 버전으로 강제로 맞춰, 플러그인/annotation processor 와의
// 버전 불일치로 인한 ClassName.canonicalName() 미존재 문제를 방지합니다.
buildscript {
    dependencies {
        // canonicalName() 메서드를 포함하는 javapoet 버전
        classpath("com.squareup:javapoet:1.13.0")
    }
}
