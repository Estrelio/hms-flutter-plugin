## 1.9.0+300 (Estrelio fork)

- Builds with current Android tooling: Android Gradle Plugin 8.3.1, `mavenCentral()` in place of the closed `jcenter()`, `namespace` set in `build.gradle` instead of the manifest's `package`, `compileSdk` and `targetSdkVersion` 35, `minSdkVersion` 21 and Java 17, as the Estrelio `huawei_push` fork does.
- `agconnect-core` 1.9.1.304 instead of 1.9.0.300, the version Huawei's other plugins in the same app resolve.
- Drops the unused `PluginRegistry.Registrar` import, a class current Flutter no longer has.
- Android only: the iOS plugin is no longer declared, so an app's iOS build does not take its pod, which targets iOS 8 and builds the simulator for x86_64 only.

## 1.9.0+300
- **[Breaking Changes]**
  - setClientId, setAppId, setClientSecret methods removed. You can use buildInstance method for achieving same functionality.
  - buildInstance, getRoutePolicy, getString, getPackagename methods added.
  
## 1.6.0+300
- **[Breaking Changes]**
  - Update version.

## 1.3.0+300
- **[Breaking Changes]**
    - Updated only the plugin version number.
    
## 1.2.0+300

* Update version.
* 
## 1.1.0+300

* initial release.
