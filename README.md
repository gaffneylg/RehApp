# HandStep

HandStep is a small native Android rehabilitation-practice app built with Kotlin and Jetpack Compose. It includes a one-dot reach task, a simultaneous multi-finger coordination task, and a household-object matching task.

## Compatibility

- Minimum Android version: Android 8.0 (API 26)
- Compile/target SDK: 35
- Built with Android Gradle Plugin 8.7.3 and Kotlin 2.0.21

This covers many devices released within roughly the last four years, as well as some older devices. Actual compatibility depends on device support and available Android system updates.

## Activities

- **Reach and place:** Drag a 56 dp dot into the centered 84 dp square.
- **Move together:** Use three simultaneous touch pointers to move each dot to a square edge; all dots must be at the target border while the touches overlap.
- **Name the object:** Identify a household object from three large word buttons: the correct spelling, a small misspelling, and a similar object.

The object illustrations currently use system emoji as lightweight stand-ins; replace them with reviewed, culturally appropriate illustrations if this app is prepared for clinical or public release.

## Build and run

Open the project in Android Studio, allow Gradle sync, and ensure Android SDK Platform 35 and a Java 17 JDK are installed. Select the `app` run configuration and launch it on an Android 8.0+ emulator or connected device. The Gradle build can also be run from the project root with `gradle :app:assembleDebug` once Gradle and the Android SDK are installed.

## Safety and scope

This is a user-interface prototype, not a medical device or an individualized therapy plan. It does not record performance or adjust difficulty. Patients should use it under guidance from a qualified clinician, and stop if practice causes pain, unusual fatigue, or other concerning symptoms. Have a rehabilitation professional review the interaction design and instructions before real-world use.
