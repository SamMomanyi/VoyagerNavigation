This is a Kotlin Multiplatform project targeting Android, iOS, Desktop (JVM).

* [/composeApp](./composeApp/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./composeApp/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./composeApp/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./composeApp/src/jvmMain/kotlin)
    folder is the appropriate location.

* [/iosApp](./iosApp/iosApp) contains iOS applications. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run Desktop (JVM) Application

To build and run the development version of the desktop app, use the run configuration from the run widget
in your IDE’s toolbar or run it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:run
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:run
  ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…🛸 Voyager KMP NavigationA demonstration of Voyager, a pragmatic and type-safe navigation library built specifically for Compose Multiplatform. This project showcases how to handle complex screen stacks and persistent tab navigation across Android, iOS, and Desktop.🚀 Core Navigation ConceptsThis app implements the three pillars of Voyager:Screens: Every destination is a data class or object implementing the Screen interface, allowing for type-safe argument passing without string routes.Navigator: A state-aware stack API that manages push, pop, and replace operations with built-in support for platform back-handling.TabNavigator: Implements a sibling-based navigation pattern (like the YouTube app) where tab state is preserved even when switching between views.✨ Key FeaturesTransitions: Smooth UI flow using SlideTransition and FadeTransition.Tabbed UI: Persistent bottom bar navigation using Voyager’s TabNavigator.Nested Navigation: Each tab maintains its own independent navigation stack.ScreenModel: Clean architecture using Voyager’s lifecycle-aware version of a ViewModel to survive configuration changes.🛠️ Tech StackToolPurposeCompose MultiplatformShared UI FrameworkVoyager CoreStack-based NavigationVoyager TabBottom Bar / Tab ManagementVoyager TransitionsNavigation AnimationsKoinDependency Injection📦 Getting StartedClone: git clone https://github.com/SamMomanyi/VoyagerNavigation.gitSetup: Ensure you have JDK 17+ and the latest Android Studio.Run: Select your target (Android, Desktop, or iOS) and hit Run. 
