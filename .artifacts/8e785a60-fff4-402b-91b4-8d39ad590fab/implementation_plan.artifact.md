# Fix Unresolved Reference 'array' in Type.kt

The project is failing to build because `R.array.com_google_android_gms_fonts_certs` is referenced in `Type.kt` but the corresponding resource is not defined in any XML file. This resource is required for the Google Fonts provider to verify its identity.

## Proposed Changes

### [Android Resources]

#### [NEW] [font_certs.xml](file:///C:/Users/ashle/AndroidStudioProjects/SomiyakHarsiya/app/src/main/res/values/font_certs.xml)
Create a new resource file to define the certificate hashes for the Google Fonts provider.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to verify that the unresolved reference error is resolved and the project builds successfully.
