plugins {
    id("telematics.android.feature")
}

android {
    namespace = "com.telematics.feed"

    defaultConfig {
        manifestPlaceholders["MAPS_API_KEY"] = AppConfig.AMAP_API
    }
}

dependencies {
    implementation(libs.google.play.services.maps)
}
