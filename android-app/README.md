# Kell Electricals — Android app

Native Android implementation (Kotlin + Jetpack Compose) of the 12 screens
from `project/Kell Electricals - Onboarding.dc.html` (the Claude Design
handoff bundle in the repo root).

## Scope of this pass

Per the design's own labeling, this is the onboarding/login flow, the
client booking flow, and the technician job flow — 12 screens total:

1. Splash
2. Choose role
3. Client sign in
4. Create account
5. Verify phone (OTP)
6. Technician sign in
7. Home (client)
8. Service detail
9. Schedule
10. Booking confirmed
11. Job queue (technician)
12. Job detail

Screens are pixel-matched to the source `.dc.html` with placeholder data
and are wired together with real navigation (Navigation Compose) and basic
tap-to-navigate flows. Text fields are editable, but there is **no backend,
no persisted state, no auth, and no real OTP/booking/assignment logic** —
matching the "static screens" scope this pass targeted. The two "Call"
buttons and the job-detail phone link do dial out via a real
`ACTION_DIAL` intent, since that's just an OS handoff rather than app logic.

## Design system → code mapping

- Colors, spacing, radii, and the dark app-scope palette come from
  `project/_ds/classical-*/styles.css` (Classical design system) and the
  `.kell-app` overrides at the top of the `.dc.html`. See
  `ui/theme/Color.kt`.
- Typography: the system pins Cormorant Garamond (headings) and Lora
  (body) from Google Fonts. Both ship as variable-weight TTFs in
  `res/font/`, selected via `FontVariation` at the two weights the CSS
  actually uses (400 / 600). See `ui/theme/Type.kt`.
- Reusable pieces (`.btn`, `.card`, `.field`/`.input`, `.tag`, `.seg`, the
  OTP boxes, role cards, avatar placeholders) live in
  `ui/components/KellComponents.kt`, one Compose composable per CSS
  component class.
- The Android device frame / mock status bar in `android-frame.jsx` is a
  design-tool preview aid only — it has no counterpart here; the real app
  just runs edge-to-edge under the system status bar.

## Structure

```
app/src/main/java/com/kellelectricals/app/
  MainActivity.kt
  navigation/       — Routes + NavHost wiring all 12 screens
  ui/theme/         — Color, Type (fonts + text styles), Theme
  ui/components/    — shared building blocks
  ui/screens/       — one file per screen
```

## Building

Requires Android Studio (or the Android SDK + `compileSdk 35`) and network
access to Google's Maven repo (`dl.google.com` / `maven.google.com`) to
resolve the Android Gradle Plugin, AndroidX and Compose dependencies —
neither was available in the sandbox this was authored in, so the code was
written and reviewed by hand rather than verified with a real
`./gradlew assembleDebug`. Open the `android-app/` folder in Android
Studio (Ladybird/2024.2+) and let it sync, or run:

```
./gradlew assembleDebug
```

`minSdk` is 26 (Android 8.0), chosen so the variable-weight fonts can use
`FontVariation` for the semibold heading weight everywhere.
