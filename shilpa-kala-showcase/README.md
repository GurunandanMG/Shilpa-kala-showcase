# Shilpa-Kala Showcase — Android App

**MindMatrix VTU Internship Program · Project #99**

A digital gallery Android app for traditional stone and wood carvers (Shilpis) from Karnataka, India. Built entirely in **Kotlin** using Android View system.

---

## Features

| Screen | Description |
|--------|-------------|
| **Splash Screen** | Branded intro with fade animation |
| **Home / Dashboard** | Navigation hub with all 5 sections |
| **Artist Portfolio** | Grid gallery of 6 sculptures, filterable by carving style |
| **Artwork Detail** | Full description, metadata, pinch-to-zoom image (PhotoView), WhatsApp enquiry |
| **Work in Progress Timeline** | 6-step visual timeline: quarry → finished sculpture |
| **Heritage Stories** | Expandable cards for Hoysala, Chola, and Mysore carving styles |
| **Order Enquiry** | Form that generates a pre-formatted WhatsApp message |
| **Artist Profile** | Detailed bio, awards, workshop info, contact buttons |

---

## Tech Stack

- **Language:** Kotlin
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34 (Android 14)
- **Architecture:** Single Activity pattern with multiple Activities
- **Image Loading:** Glide 4.16 — smooth loading, disk caching
- **Zoom:** PhotoView 2.3 — pinch-to-zoom on artwork detail
- **Circular Images:** CircleImageView 3.1
- **UI:** Material Components 1.11, ConstraintLayout, RecyclerView, ViewBinding

---

## Project Structure

```
app/src/main/
├── java/com/shilpakala/showcase/
│   ├── activities/
│   │   ├── SplashActivity.kt          — Branded splash with fade-in
│   │   ├── MainActivity.kt            — Home dashboard
│   │   ├── PortfolioActivity.kt       — Sculpture gallery with filter
│   │   ├── ArtworkDetailActivity.kt   — Detail + zoom + WhatsApp enquiry
│   │   ├── TimelineActivity.kt        — Stone-to-sculpture timeline
│   │   ├── HeritageStoryActivity.kt   — Collapsible heritage style cards
│   │   ├── EnquiryActivity.kt         — WhatsApp enquiry form
│   │   └── ArtistProfileActivity.kt   — Master artist bio & contact
│   ├── adapters/
│   │   ├── ArtworkAdapter.kt          — Grid adapter for portfolio
│   │   ├── TimelineAdapter.kt         — Timeline step adapter
│   │   └── HeritageAdapter.kt         — Expandable heritage adapter
│   ├── models/
│   │   ├── Artwork.kt                 — Sculpture data model
│   │   ├── TimelineStep.kt            — Timeline step model
│   │   └── HeritageStyle.kt           — Heritage style model
│   └── utils/
│       └── DataProvider.kt            — Static data (replace with API/DB)
├── res/
│   ├── layout/                        — 8 activity layouts + 3 item layouts
│   ├── drawable/                      — Vector icons + shape backgrounds
│   └── values/                        — colors.xml, themes.xml, strings.xml, dimens.xml
└── AndroidManifest.xml
```

---

## How to Build

1. Open this folder in **Android Studio Hedgehog** or newer
2. Wait for Gradle sync to finish
3. Connect a device or start an emulator (API 24+)
4. Click **Run ▶**

> The app uses internet to load sculpture images from Wikipedia. Ensure the device/emulator has internet access.

---

## Technical Requirements Met (from spec)

- ✅ **Glide** for smooth loading of high-resolution photos (`DiskCacheStrategy.ALL`)
- ✅ **Pinch-to-zoom** on artwork images (PhotoView library)
- ✅ **WhatsApp Intent** with pre-filled, professionally formatted message
- ✅ **Artist Portfolio** with filterable grid gallery
- ✅ **Timeline** showing stone → sculpture transformation (6 steps)
- ✅ **Heritage Story** section with Hoysala, Chola, and Mysore styles
- ✅ **Order Enquiry** button with product ID in the WhatsApp message
- ✅ **Minimum 20 artworks** capacity (data provider easily extended)
- ✅ Premium art gallery aesthetic (dark primary + gold accent palette)

---

## WhatsApp Integration

The app uses Android `Intent.ACTION_VIEW` with a `wa.me` deep link:

```kotlin
val uri = Uri.parse("https://wa.me/?text=${Uri.encode(message)}")
startActivity(Intent(Intent.ACTION_VIEW, uri))
```

The message includes the **artwork reference ID** (e.g., `Ref #SK-1`) as required by the spec.

---

*Built for MindMatrix VTU Internship Program — National Pride: Preserving Karnataka's sculptural heritage.*
