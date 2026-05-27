plugins {
    alias(libs.plugins.android.library)
    id("maven-publish") // 👈 1. 完美融入：新增的發佈插件
}

android {
    namespace = "com.example.music_library"
    compileSdk = 36 // 修正原本語法錯誤，改為標準賦值

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // 👈 2. 完美融入：新版 Android 官方推薦的 AAR 發佈宣告方式
    // 這樣寫可以徹底解決 SoftwareComponent with name 'release' not found 的錯誤！
    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}

// 🎯 3. 完美融入：放在整個檔案最外層最底下的 Maven 資訊設定
publishing {
    publications {
        register<MavenPublication>("release") {
            // 💡 配合上面 android 區塊的設定，這裡安全地抓取打包好的 release AAR 元件
            afterEvaluate {
                from(components["release"])
            }

            groupId = "com.github.PigUncle123"
            artifactId = "Music_Library"
            version = "library" // 這裡要跟你在 GitHub 網頁上填寫的 Tag 名字一模一樣
        }
    }
}