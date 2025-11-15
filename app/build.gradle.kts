plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.tuananh_bt"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.tuananh_bt"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    // Material Components (chứa TabLayout)
    implementation("com.google.android.material:material:1.12.0")
    // Hoặc phiên bản mới nhất
    // RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    // Hoặc phiên bản mới nhất
    // ViewPager2 (được khuyến nghị thay thế cho ViewPager cũ)
    implementation("androidx.viewpager2:viewpager2:1.0.0")
}