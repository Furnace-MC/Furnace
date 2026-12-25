pluginManagement {
    repositories {
        maven("https://repo.papermc.io/repository/maven-public/")
        gradlePluginPortal()
    }
}

rootProject.name = "Furnace"

include("furnace-api", "furnace-server", "furnace-plugin-test", "furnace-test", "furnace-compat-paper", "furnace-datafix")
// 바닐라 데이터 도구 모듈: furnace-compat-paper 의 shim 생성기가 빌드에 쓴다.
include("vanilla-extract")
project(":vanilla-extract").projectDir = file("tools/vanilla-extract")
