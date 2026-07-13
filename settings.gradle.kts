pluginManagement {
    repositories {
        // 阿里云 Google 镜像（加速国内下载）
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        // 阿里云公共仓库镜像
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        // 阿里云 Gradle 插件门户镜像
        maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin") }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        google()
        mavenCentral()
    }
}

rootProject.name = "LiyuGuardian"
include(":app")
