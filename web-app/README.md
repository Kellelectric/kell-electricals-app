# Kell Electricals — web app

React + TypeScript + Vite implementation of the same 12 screens as
`android-app/` (splash, role choice, client sign-in/sign-up/OTP,
technician sign-in, home, service detail, schedule, booking confirmed,
job queue, job detail), built for the browser instead of native Android.
Design source: `project/Kell Electricals - Onboarding.dc.html` and the
Classical design system in `project/_ds/`.

Same scope as the Android app: pixel-matched screens, editable fields,
real client-side navigation (react-router), no backend/auth/persistence.
"Call" links are plain `tel:` anchors.

## Structure

```
src/
  theme/theme.css     — design tokens + component classes, ported from
                         project/_ds/classical-*/styles.css and the
                         .kell-app dark overrides in the .dc.html
  components/Kell.tsx — shared building blocks (Button, Card, TextField,
                         Tag, RoleCard, OtpBoxes, SegOption, ...)
  screens/*.tsx        — one component per screen
  App.tsx              — route table
```

Fonts (Cormorant Garamond for headings, Lora for body) load from Google
Fonts via `index.html`, matching the design system's own font choice.

## Running it

```
npm install
npm run dev       # dev server with hot reload
npm run build     # production build to dist/
npm run preview   # serve the production build locally
```

This was built and verified in-session: `npm run build` succeeds and the
built app was screenshotted end-to-end (all 12 routes, real Chromium)
to confirm it renders as intended.
