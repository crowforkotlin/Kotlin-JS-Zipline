import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootExtension

plugins {

  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.android.library)
  alias(libs.plugins.zipline)
  alias(libs.plugins.kotlin.serialization)

}

kotlin {
  androidTarget()

  js {
    browser()
    binaries.executable()
  }

  iosArm64()
  iosX64()
  iosSimulatorArm64()

  applyDefaultHierarchyTemplate()

  sourceSets {
    val commonMain by getting {
      dependencies {
        implementation(libs.zipline)
      }
    }
    val hostMain by creating {
      dependsOn(commonMain)
      dependencies {
        implementation(libs.zipline.loader)
        api(libs.okio.core)
      }
    }

    val androidMain by getting {
      dependsOn(hostMain)
      dependencies {
        implementation(libs.okhttp)
      }
    }
    val iosMain by getting {
      dependsOn(hostMain)
    }
  }
}

android {
  compileSdk = 36
  namespace = "app.cash.zipline.samples.worldclock.presenters"
  defaultConfig {
    minSdk = 23
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
}

zipline {
  mainFunction.set("app.cash.zipline.samples.worldclock.main")
}

plugins.withType<YarnPlugin> {
  the<YarnRootExtension>().yarnLockAutoReplace = true
}
