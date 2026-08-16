# Implementation Plan - Fix Unresolved Reference 'array'

The build is failing because `R.array.com_google_android_gms_fonts_certs` is referenced in `Type.kt` but the corresponding resource array is not defined in the project's XML resources. This is a common requirement when using Google Fonts in Android.

## Proposed Changes

### [Resources]

#### [NEW] [font_certs.xml](file:///C:/Users/ashle/AndroidStudioProjects/SomiyakHarsiya/app/src/main/res/values/font_certs.xml)
- Define the `com_google_android_gms_fonts_certs` array and its associated certificate strings. This will allow the build system to generate the `R.array` class and the specific identifier used in `Type.kt`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to verify that the build error is resolved.
