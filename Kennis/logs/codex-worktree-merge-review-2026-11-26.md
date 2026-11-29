# Codex worktree merge review — 2026-11-26

Repository: `C:\Users\Daniël\Desktop\Codex`
Current branch: `codex/share-global-skills-and-handoff` at `cfbb4bed2f5d5c24c349ec364bd612ac777a9f04`

The pure-additions commit `512a646` adds 188 paths. Its tree exactly matches the current checkout, so no content needs to be merged from it. Every changed path in the remaining commits is listed below.

## `1e91d84` — chore: sync changed submodule revisions

Path counts: M=5

```text
M	Website
M	klanten/WebsitePapa2
M	projecten/N-Lang
M	projecten/calorie-tracker-android
M	projecten/fitness-app
```

Submodule pointer details:

```diff
diff --git a/Website b/Website
index f230ea6..e4565a6 160000
--- a/Website
+++ b/Website
@@ -1 +1 @@
-Subproject commit f230ea6d5e01160ff4c0fbe7afa956a52648d825
+Subproject commit e4565a655e70c5349c0f1bf5c2d01b980b66c706
diff --git a/klanten/WebsitePapa2 b/klanten/WebsitePapa2
index 581148d..f2b325f 160000
--- a/klanten/WebsitePapa2
+++ b/klanten/WebsitePapa2
@@ -1 +1 @@
-Subproject commit 581148d4b60fdfdd3f4a30f8f32d203ba5c10d28
+Subproject commit f2b325fd6c82acbb0073e3c6dcb7d04f6920f0f1
diff --git a/projecten/N-Lang b/projecten/N-Lang
index 4bf8647..119b095 160000
--- a/projecten/N-Lang
+++ b/projecten/N-Lang
@@ -1 +1 @@
-Subproject commit 4bf8647fa214b4452932c373336a44f071368e01
+Subproject commit 119b09592f2e56a847ddab2b4e958629d6a73437
diff --git a/projecten/calorie-tracker-android b/projecten/calorie-tracker-android
index 039d3fd..50aca55 160000
--- a/projecten/calorie-tracker-android
+++ b/projecten/calorie-tracker-android
@@ -1 +1 @@
-Subproject commit 039d3fd3f92911438688d42ba110b0cdf3ac8b0e
+Subproject commit 50aca5578ebd0bf58adfdc3ea173a7b7e55abeb9
diff --git a/projecten/fitness-app b/projecten/fitness-app
index 3447bae..ebea8b3 160000
--- a/projecten/fitness-app
+++ b/projecten/fitness-app
@@ -1 +1 @@
-Subproject commit 3447bae3da6274de25a2665de94d682057be17a5
+Subproject commit ebea8b3c2b23d5fd4dfd3a0d2fe45f6a19278e79
```

## `63290a1` — chore: hand off complete workspace changes

Path counts: A=584, D=1213, M=11, R=7

```text
M	.agents/skills/device-switch-recieve/SKILL.md
M	AGENTS.md
A	Kennis/company/customers/PapaLogo.png
A	Kennis/company/customers/WebsitePapa2-design-qa.md
A	Kennis/company/email-afbeeldingen/kennismaking-email.jpg
A	Kennis/company/email-afbeeldingen/kennismaking-huisstijl.png
A	Kennis/company/email-afbeeldingen/kennismaking.png
A	Kennis/company/email-afbeeldingen/oplevering-email.jpg
A	Kennis/company/email-afbeeldingen/oplevering-huisstijl.png
A	Kennis/company/email-afbeeldingen/oplevering.png
A	Kennis/company/email-afbeeldingen/voorstel-voortgang-email.jpg
A	Kennis/company/email-afbeeldingen/voorstel-voortgang-huisstijl.png
A	Kennis/company/email-afbeeldingen/voorstel-voortgang.png
A	Kennis/company/ollo/ACCESSIBILITY-QA-2026-10-19.md
A	Kennis/company/ollo/ANDROID-USAGE-PERMISSIONS-2026-10-20.md
M	Kennis/company/ollo/BACKLOG.md
A	Kennis/company/ollo/BLOCKING-RELIABILITY-2026-10-19.md
M	Kennis/company/ollo/DATA-SAFETY-WORKSHEET.md
A	Kennis/company/ollo/DEPENDENCY-NOTICE-ACCEPTANCE-2026-10-19.md
A	Kennis/company/ollo/DESIGN-DIRECTION-RESEARCH-2026-10-24.md
A	Kennis/company/ollo/DESIGN-REFERENCE-ATLAS-2026-10-24.md
M	Kennis/company/ollo/ENGLISH-PRIVACY-POLICY-DRAFT.md
M	Kennis/company/ollo/FEATURE-RESEARCH.md
M	Kennis/company/ollo/GOOGLE-SDK-TERMS-REVIEW.md
A	Kennis/company/ollo/PRODUCT-WORK-2026-10-20.md
M	Kennis/company/ollo/PRODUCTION-READINESS.md
M	Kennis/company/ollo/README.md
A	Kennis/company/ollo/STARTUP-INVESTIGATION-2026-10-19.md
A	Kennis/company/ollo/USP-ONBOARDING-RESEARCH-2026-10-20.md
A	Kennis/company/ollo/assets/design-directions/2026-10-24/concept-manifest.json
A	Kennis/company/ollo/assets/design-directions/2026-10-24/margin-notes-prompt.txt
A	Kennis/company/ollo/assets/design-directions/2026-10-24/margin-notes.png
A	Kennis/company/ollo/assets/design-directions/2026-10-24/pocket-console-prompt.txt
A	Kennis/company/ollo/assets/design-directions/2026-10-24/pocket-console.png
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/breathwrk-22a34ba5.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/duolingo-fa963b87.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/forest-faa0e4b3.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/forest-fb6274de.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/headspace-c7fcbf0d.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/headspace-d5b9ff12.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/jomo-ef76690d.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/jomo-ff9de1b3.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/opal-b7a85dff.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/opal-f4a87447.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/oura-f2b123f2.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/stoic--261d032c.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/stoic--29493be0.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/references/things-3-feadd020.webp
A	Kennis/company/ollo/assets/design-directions/2026-10-24/source-manifest.json
A	Kennis/company/ollo/assets/design-directions/2026-10-24/window-seat-prompt.txt
A	Kennis/company/ollo/assets/design-directions/2026-10-24/window-seat.png
A	Kennis/company/resend-template-backup-2026-11-06T21-39-36-601Z.json
A	Kennis/company/resend-templates.md
A	Kennis/personal/larp-dashboard/research/phantom-video-report.md
A	Kennis/personal/larp-dashboard/research/shopify-video-report.md
A	Kennis/personal/larp-dashboard/research/youtube-studio-video-report.md
M	WebsiteMagisData
D	fitness-app-worktree
D	overig/commands.md
D	overig/docs/superpowers/plans/2026-08-08-schaakapp.md
D	overig/docs/superpowers/specs/2026-08-08-schaakapp-design.md
D	overig/templates/README.md
D	overig/templates/Restaurant_landing.png
D	overig/templates/plumber/.gitignore
D	overig/templates/plumber/AGENTS.md
D	overig/templates/plumber/CLAUDE.md
D	overig/templates/plumber/README.md
D	overig/templates/plumber/design-assets/plumber_landing.html
D	overig/templates/plumber/design-assets/plumber_landing.png
D	overig/templates/plumber/design-assets/plumber_landing_example.png
D	overig/templates/plumber/eslint.config.mjs
D	overig/templates/plumber/next.config.ts
D	overig/templates/plumber/package-lock.json
D	overig/templates/plumber/package.json
D	overig/templates/plumber/postcss.config.mjs
D	overig/templates/plumber/public/file.svg
D	overig/templates/plumber/public/globe.svg
D	overig/templates/plumber/public/next.svg
D	overig/templates/plumber/public/vercel.svg
D	overig/templates/plumber/public/window.svg
D	overig/templates/plumber/src/app/contact/page.tsx
D	overig/templates/plumber/src/app/cookies/page.tsx
D	overig/templates/plumber/src/app/diensten/page.tsx
D	overig/templates/plumber/src/app/favicon.ico
D	overig/templates/plumber/src/app/globals.css
D	overig/templates/plumber/src/app/layout.tsx
D	overig/templates/plumber/src/app/page.tsx
D	overig/templates/plumber/src/app/privacy/page.tsx
D	overig/templates/plumber/src/app/projecten/page.tsx
D	overig/templates/plumber/src/app/tarieven/page.tsx
D	overig/templates/plumber/src/app/voorwaarden/page.tsx
D	overig/templates/plumber/src/app/werkgebied/page.tsx
D	overig/templates/plumber/src/components/Footer.tsx
D	overig/templates/plumber/src/components/Header.tsx
D	overig/templates/plumber/src/components/LocalBusinessSchema.tsx
D	overig/templates/plumber/tsconfig.json
D	overig/templates/real_estate_landing.html
D	overig/templates/real_estate_landing.png
D	overig/templates/restaurant_landing.html
A	projecten/Fallacy/dist/assets/index-BAradygH.css
A	projecten/Fallacy/dist/assets/index-DYgiVQjx.js
A	projecten/Fallacy/dist/favicon.svg
A	projecten/Fallacy/dist/icons.svg
A	projecten/Fallacy/dist/index.html
D	projecten/Google-Flow-Video-System/.gitignore
D	projecten/Google-Flow-Video-System/setup.ps1
D	projecten/Google-Flow-Video-System/workflow.mjs
D	projecten/Google-Flow-Video-System/workflow.test.mjs
A	projecten/Learnins
D	projecten/Marketing/Posts/founder-672.png
D	projecten/Marketing/Posts/founder-672.webp
D	projecten/Marketing/Posts/pomelli_creative_image_9_16_0628.png
D	projecten/Marketing/hero-video/.gitignore
D	projecten/Marketing/hero-video/package-lock.json
D	projecten/Marketing/hero-video/package.json
D	projecten/Marketing/hero-video/public/barber-website.jpeg
D	projecten/Marketing/hero-video/public/case-consultancy.webp
D	projecten/Marketing/hero-video/public/case-hovenier.webp
D	projecten/Marketing/hero-video/public/logo-full.webp
D	projecten/Marketing/hero-video/public/logo-icon.webp
D	projecten/Marketing/hero-video/public/plumber-website.jpeg
D	projecten/Marketing/hero-video/src/LocalBusinessHero.tsx
D	projecten/Marketing/hero-video/src/Root.tsx
D	projecten/Marketing/hero-video/src/index.ts
D	projecten/Marketing/hero-video/tsconfig.json
D	projecten/Marketing/magisdata-lokale-bedrijven-hero.mp4
D	projecten/Marketing/youtube/.env.example
D	projecten/Marketing/youtube/.gitignore
D	projecten/Marketing/youtube/.prettierrc
D	projecten/Marketing/youtube/README.md
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/assets/local-ai-ui.svg
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/brief.md
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/captions.json
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/metadata.json
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/outline.md
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/script.json
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/script.md
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/sources.md
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/storyboard.json
D	projecten/Marketing/youtube/content/videos/ai-privacy-switch/voice-config.json
D	projecten/Marketing/youtube/content/videos/full-length-template/assets/README.md
D	projecten/Marketing/youtube/content/videos/full-length-template/brief.md
D	projecten/Marketing/youtube/content/videos/full-length-template/captions.json
D	projecten/Marketing/youtube/content/videos/full-length-template/metadata.json
D	projecten/Marketing/youtube/content/videos/full-length-template/outline.md
D	projecten/Marketing/youtube/content/videos/full-length-template/script.json
D	projecten/Marketing/youtube/content/videos/full-length-template/script.md
D	projecten/Marketing/youtube/content/videos/full-length-template/sources.md
D	projecten/Marketing/youtube/content/videos/full-length-template/storyboard.json
D	projecten/Marketing/youtube/content/videos/full-length-template/voice-config.json
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/brief.md
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/captions.json
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/metadata.json
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/outline.md
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/qa-report.json
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/script.json
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/script.md
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/sources.md
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/storyboard.json
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/voice-config.json
D	projecten/Marketing/youtube/content/videos/qwen38-max-release/voice-manifest.json
D	projecten/Marketing/youtube/docs/channel-blueprint.md
D	projecten/Marketing/youtube/docs/content-pillars.md
D	projecten/Marketing/youtube/docs/fish-audio-guide.md
D	projecten/Marketing/youtube/docs/implementation-report.md
D	projecten/Marketing/youtube/docs/production-runbook.md
D	projecten/Marketing/youtube/docs/qa-checklist.md
D	projecten/Marketing/youtube/docs/remotion-guidelines.md
D	projecten/Marketing/youtube/docs/script-style-guide.md
D	projecten/Marketing/youtube/docs/visual-style-guide.md
D	projecten/Marketing/youtube/docs/voice-permission.md
D	projecten/Marketing/youtube/docs/youtube-policy-checklist.md
D	projecten/Marketing/youtube/eslint.config.mjs
D	projecten/Marketing/youtube/package-lock.json
D	projecten/Marketing/youtube/package.json
D	projecten/Marketing/youtube/public/videos/ai-privacy-switch/assets/local-ai-ui.svg
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/api.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/api.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/close.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/close.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/context.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/context.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/hook.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/hook.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/limits.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/limits.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/mixture-of-experts.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/mixture-of-experts.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/release.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/release.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/test.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/test.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/thinking.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/thinking.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/verdict.mp3
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/audio/verdict.wav
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/captions.json
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/metadata.json
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/script.json
D	projecten/Marketing/youtube/public/videos/qwen38-max-release/storyboard.json
D	projecten/Marketing/youtube/remotion.config.ts
D	projecten/Marketing/youtube/research/analysis/comparison.md
D	projecten/Marketing/youtube/research/analysis/devsplainer-analysis.md
D	projecten/Marketing/youtube/research/analysis/evidence.csv
D	projecten/Marketing/youtube/research/analysis/frame-extraction-warnings.json
D	projecten/Marketing/youtube/research/analysis/gallery.html
D	projecten/Marketing/youtube/research/analysis/kaiexplains-analysis.md
D	projecten/Marketing/youtube/research/analysis/pattern-dataset.json
D	projecten/Marketing/youtube/research/channel-sources.json
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/19xCOJxWU0A.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/3DhgRoP54H8.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/EfuLE8jKhU4.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/Ez4siJMzLX8.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/F3rmpMNoZP4.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/MYPLpkENs7A.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/VMcGuTg30gQ.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/jgYktxRm9oI.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/kIotDKOpfV4.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/contact-sheets/pI9uZGoIchA.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/19xCOJxWU0A/scene-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/3DhgRoP54H8/scene-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/EfuLE8jKhU4/scene-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/Ez4siJMzLX8/scene-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/F3rmpMNoZP4/scene-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/MYPLpkENs7A/scene-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/VMcGuTg30gQ/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/jgYktxRm9oI/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/kIotDKOpfV4/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/early-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/frames.json
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-07.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-08.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-09.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-10.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-11.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-12.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-13.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-14.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/later-15.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/scene-03.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/scene-04.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/scene-05.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/frames/pI9uZGoIchA/scene-06.jpg
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/19xCOJxWU0A.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/19xCOJxWU0A.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/19xCOJxWU0A.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/19xCOJxWU0A.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/19xCOJxWU0A.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/3DhgRoP54H8.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/3DhgRoP54H8.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/3DhgRoP54H8.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/3DhgRoP54H8.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/3DhgRoP54H8.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/EfuLE8jKhU4.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/EfuLE8jKhU4.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/EfuLE8jKhU4.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/EfuLE8jKhU4.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/EfuLE8jKhU4.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/Ez4siJMzLX8.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/Ez4siJMzLX8.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/Ez4siJMzLX8.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/Ez4siJMzLX8.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/Ez4siJMzLX8.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/F3rmpMNoZP4.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/F3rmpMNoZP4.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/F3rmpMNoZP4.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/F3rmpMNoZP4.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/F3rmpMNoZP4.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/MYPLpkENs7A.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/MYPLpkENs7A.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/MYPLpkENs7A.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/MYPLpkENs7A.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/MYPLpkENs7A.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/VMcGuTg30gQ.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/VMcGuTg30gQ.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/VMcGuTg30gQ.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/VMcGuTg30gQ.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/VMcGuTg30gQ.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/jgYktxRm9oI.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/jgYktxRm9oI.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/jgYktxRm9oI.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/jgYktxRm9oI.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/jgYktxRm9oI.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/kIotDKOpfV4.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/kIotDKOpfV4.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/kIotDKOpfV4.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/kIotDKOpfV4.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/kIotDKOpfV4.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/pI9uZGoIchA.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/pI9uZGoIchA.en.vtt
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/pI9uZGoIchA.info.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/pI9uZGoIchA.timed.json
D	projecten/Marketing/youtube/research/channels/devsplainer/transcripts/pI9uZGoIchA.txt
D	projecten/Marketing/youtube/research/channels/devsplainer/videos.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/-UxcljWN49I.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/5E3qTmQPmP8.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/HPAh1uiE2z0.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/MgHQncHjDhs.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/Y_34JZmZElg.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/YgyyWDGeQWM.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/cGhT8G408lA.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/k26fT4athQs.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/mtk8p8czzDU.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/contact-sheets/tjdCBCr4qhQ.png
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/-UxcljWN49I/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/scene-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/5E3qTmQPmP8/scene-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/HPAh1uiE2z0/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/MgHQncHjDhs/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/Y_34JZmZElg/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/YgyyWDGeQWM/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/cGhT8G408lA/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/k26fT4athQs/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/mtk8p8czzDU/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/early-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/frames.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-01.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-02.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-03.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-04.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-05.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-06.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-07.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-08.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-09.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-10.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-11.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-12.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-13.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-14.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/frames/tjdCBCr4qhQ/later-15.jpg
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/-UxcljWN49I.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/-UxcljWN49I.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/-UxcljWN49I.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/-UxcljWN49I.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/-UxcljWN49I.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/5E3qTmQPmP8.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/5E3qTmQPmP8.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/5E3qTmQPmP8.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/5E3qTmQPmP8.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/5E3qTmQPmP8.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/HPAh1uiE2z0.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/HPAh1uiE2z0.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/HPAh1uiE2z0.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/HPAh1uiE2z0.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/HPAh1uiE2z0.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/MgHQncHjDhs.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/MgHQncHjDhs.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/MgHQncHjDhs.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/MgHQncHjDhs.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/MgHQncHjDhs.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/Y_34JZmZElg.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/Y_34JZmZElg.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/Y_34JZmZElg.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/Y_34JZmZElg.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/Y_34JZmZElg.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/YgyyWDGeQWM.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/YgyyWDGeQWM.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/YgyyWDGeQWM.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/YgyyWDGeQWM.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/YgyyWDGeQWM.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/cGhT8G408lA.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/cGhT8G408lA.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/cGhT8G408lA.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/cGhT8G408lA.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/cGhT8G408lA.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/k26fT4athQs.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/k26fT4athQs.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/k26fT4athQs.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/k26fT4athQs.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/k26fT4athQs.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/mtk8p8czzDU.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/mtk8p8czzDU.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/mtk8p8czzDU.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/mtk8p8czzDU.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/mtk8p8czzDU.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/tjdCBCr4qhQ.en-orig.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/tjdCBCr4qhQ.en.vtt
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/tjdCBCr4qhQ.info.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/tjdCBCr4qhQ.timed.json
D	projecten/Marketing/youtube/research/channels/kaiexplains/transcripts/tjdCBCr4qhQ.txt
D	projecten/Marketing/youtube/research/channels/kaiexplains/videos.json
D	projecten/Marketing/youtube/scripts/captions/build.ts
D	projecten/Marketing/youtube/scripts/cli.ts
D	projecten/Marketing/youtube/scripts/lib/files.ts
D	projecten/Marketing/youtube/scripts/lib/paths.ts
D	projecten/Marketing/youtube/scripts/lib/process.ts
D	projecten/Marketing/youtube/scripts/qa/qa.ts
D	projecten/Marketing/youtube/scripts/research/build-gallery.mjs
D	projecten/Marketing/youtube/scripts/research/channels.ts
D	projecten/Marketing/youtube/scripts/research/extract-frames.mjs
D	projecten/Marketing/youtube/scripts/research/finalize-partial-frames.mjs
D	projecten/Marketing/youtube/scripts/research/gallery.ts
D	projecten/Marketing/youtube/scripts/research/materialize-research.mjs
D	projecten/Marketing/youtube/scripts/research/transcripts.ts
D	projecten/Marketing/youtube/scripts/video/video.ts
D	projecten/Marketing/youtube/scripts/voice/fish.ts
D	projecten/Marketing/youtube/src/Composition.tsx
D	projecten/Marketing/youtube/src/Root.tsx
D	projecten/Marketing/youtube/src/index.css
D	projecten/Marketing/youtube/src/index.ts
D	projecten/Marketing/youtube/src/pipeline/schemas.ts
D	projecten/Marketing/youtube/src/remotion/Root.tsx
D	projecten/Marketing/youtube/src/remotion/components/BrowserFrame.tsx
D	projecten/Marketing/youtube/src/remotion/components/CaptionLayer.tsx
D	projecten/Marketing/youtube/src/remotion/components/CodeBlock.tsx
D	projecten/Marketing/youtube/src/remotion/components/Comparison.tsx
D	projecten/Marketing/youtube/src/remotion/components/Diagram.tsx
D	projecten/Marketing/youtube/src/remotion/components/KineticText.tsx
D	projecten/Marketing/youtube/src/remotion/components/ProgressBar.tsx
D	projecten/Marketing/youtube/src/remotion/components/ScreenRecording.tsx
D	projecten/Marketing/youtube/src/remotion/components/SourceLabel.tsx
D	projecten/Marketing/youtube/src/remotion/compositions/ExplainerVideo.tsx
D	projecten/Marketing/youtube/src/remotion/lib/easing.ts
D	projecten/Marketing/youtube/src/remotion/lib/schemas.ts
D	projecten/Marketing/youtube/src/remotion/lib/theme.ts
D	projecten/Marketing/youtube/src/remotion/sample.ts
D	projecten/Marketing/youtube/tests/schemas.test.ts
D	projecten/Marketing/youtube/tests/transcripts.test.ts
D	projecten/Marketing/youtube/tsconfig.json
M	projecten/N-Lang
A	projecten/Ollo
D	projecten/Passcraft/app/build.gradle.kts
D	projecten/Passcraft/app/src/androidTest/java/app/passcraft/PasscraftChecks.kt
D	projecten/Passcraft/app/src/androidTest/java/app/passcraft/PasscraftFlowTest.kt
D	projecten/Passcraft/app/src/main/AndroidManifest.xml
D	projecten/Passcraft/app/src/main/java/app/passcraft/MainActivity.kt
D	projecten/Passcraft/app/src/main/java/app/passcraft/NfcTools.kt
D	projecten/Passcraft/app/src/main/java/app/passcraft/PassExport.kt
D	projecten/Passcraft/app/src/main/java/app/passcraft/PassStore.kt
D	projecten/Passcraft/app/src/main/java/app/passcraft/PasscraftApp.kt
D	projecten/Passcraft/app/src/main/res/drawable/ic_launcher.xml
D	projecten/Passcraft/app/src/main/res/values/styles.xml
D	projecten/Passcraft/app/src/main/res/xml/data_extraction_rules.xml
D	projecten/Passcraft/app/src/main/res/xml/export_paths.xml
D	projecten/Passcraft/build.gradle.kts
D	projecten/Passcraft/gradle.properties
D	projecten/Passcraft/gradle/wrapper/gradle-wrapper.jar
D	projecten/Passcraft/scripts/build.ps1
D	projecten/Passcraft/settings.gradle.kts
D	projecten/PythonProject/OpenCV/main.py
D	projecten/PythonProject/gh_2.97.0_windows_amd64.msi
D	projecten/PythonProject/opencv_vehicle_counter_learning_project.zip
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/.gitignore
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/CHECKPOINTS.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/EXPERIMENT_LOG.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/MENTOR_PROMPT.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/QUICKSTART.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/README.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/assets/REAL_VIDEO.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/assets/SYNTHETIC_VIDEO.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/assets/synthetic_preview.png
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/assets/synthetic_traffic.mp4
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/hints/01_video.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/hints/03_background_subtraction.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/hints/04_clean_mask.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/hints/05_contours.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/hints/08_tracking.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/hints/10_line_crossing.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/main.py
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/output/.gitkeep
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/requirements.txt
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/slideshow.html
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/00_setup.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/01_video.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/02_frames_roi.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/03_background_subtraction.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/04_clean_mask.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/05_contours.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/06_centers.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/07_tracking_problem.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/08_simple_tracking.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/09_track_lifecycle.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/10_line_crossing.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/11_overlay.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/stages/12_finish.md
D	projecten/PythonProject/opencv_vehicle_counter_learning_project/opencv-traffic-counter-learning/tests/README.md
D	projecten/Python_Course/.gitignore
D	projecten/Python_Course/README.md
D	projecten/Python_Course/index.html
D	projecten/Python_Course/package-lock.json
D	projecten/Python_Course/package.json
D	projecten/Python_Course/playwright.config.ts
D	projecten/Python_Course/public/projects/flappy-ai/flappy-ai.zip
D	projecten/Python_Course/public/projects/flappy-ai/starter/.gitignore
D	projecten/Python_Course/public/projects/flappy-ai/starter/README.md
D	projecten/Python_Course/public/projects/flappy-ai/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/flappy-ai/starter/fixtures/scenario.json
D	projecten/Python_Course/public/projects/flappy-ai/starter/pyproject.toml
D	projecten/Python_Course/public/projects/flappy-ai/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/flappy-ai/starter/src/flappy_ai/__init__.py
D	projecten/Python_Course/public/projects/flappy-ai/starter/src/flappy_ai/domain.py
D	projecten/Python_Course/public/projects/flappy-ai/starter/src/flappy_ai/environment.py
D	projecten/Python_Course/public/projects/flappy-ai/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/flappy-ai/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/magis-tool/magis-tool.zip
D	projecten/Python_Course/public/projects/magis-tool/starter/.gitignore
D	projecten/Python_Course/public/projects/magis-tool/starter/README.md
D	projecten/Python_Course/public/projects/magis-tool/starter/fixtures/inbox.json
D	projecten/Python_Course/public/projects/magis-tool/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/magis-tool/starter/pyproject.toml
D	projecten/Python_Course/public/projects/magis-tool/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/magis-tool/starter/src/magis_tool/__init__.py
D	projecten/Python_Course/public/projects/magis-tool/starter/src/magis_tool/domain.py
D	projecten/Python_Course/public/projects/magis-tool/starter/src/magis_tool/workflow.py
D	projecten/Python_Course/public/projects/magis-tool/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/magis-tool/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/manifest.json
D	projecten/Python_Course/public/projects/neural-from-scratch/neural-from-scratch.zip
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/.gitignore
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/README.md
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/fixtures/tiny-network.json
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/pyproject.toml
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/src/neural_from_scratch/__init__.py
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/src/neural_from_scratch/domain.py
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/src/neural_from_scratch/network.py
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/neural-from-scratch/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/recommender/recommender.zip
D	projecten/Python_Course/public/projects/recommender/starter/.gitignore
D	projecten/Python_Course/public/projects/recommender/starter/README.md
D	projecten/Python_Course/public/projects/recommender/starter/fixtures/catalog.json
D	projecten/Python_Course/public/projects/recommender/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/recommender/starter/pyproject.toml
D	projecten/Python_Course/public/projects/recommender/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/recommender/starter/src/explainable_recommender/__init__.py
D	projecten/Python_Course/public/projects/recommender/starter/src/explainable_recommender/domain.py
D	projecten/Python_Course/public/projects/recommender/starter/src/explainable_recommender/recommendations.py
D	projecten/Python_Course/public/projects/recommender/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/recommender/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/route-finder/route-finder.zip
D	projecten/Python_Course/public/projects/route-finder/starter/.gitignore
D	projecten/Python_Course/public/projects/route-finder/starter/README.md
D	projecten/Python_Course/public/projects/route-finder/starter/fixtures/graph.json
D	projecten/Python_Course/public/projects/route-finder/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/route-finder/starter/pyproject.toml
D	projecten/Python_Course/public/projects/route-finder/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/route-finder/starter/src/route_finder/__init__.py
D	projecten/Python_Course/public/projects/route-finder/starter/src/route_finder/domain.py
D	projecten/Python_Course/public/projects/route-finder/starter/src/route_finder/graph.py
D	projecten/Python_Course/public/projects/route-finder/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/route-finder/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/sports-collector/sports-collector.zip
D	projecten/Python_Course/public/projects/sports-collector/starter/.gitignore
D	projecten/Python_Course/public/projects/sports-collector/starter/README.md
D	projecten/Python_Course/public/projects/sports-collector/starter/fixtures/api-response.json
D	projecten/Python_Course/public/projects/sports-collector/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/sports-collector/starter/pyproject.toml
D	projecten/Python_Course/public/projects/sports-collector/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/sports-collector/starter/src/sports_collector/__init__.py
D	projecten/Python_Course/public/projects/sports-collector/starter/src/sports_collector/collector.py
D	projecten/Python_Course/public/projects/sports-collector/starter/src/sports_collector/domain.py
D	projecten/Python_Course/public/projects/sports-collector/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/sports-collector/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/sports-dashboard/sports-dashboard.zip
D	projecten/Python_Course/public/projects/sports-dashboard/starter/.gitignore
D	projecten/Python_Course/public/projects/sports-dashboard/starter/README.md
D	projecten/Python_Course/public/projects/sports-dashboard/starter/fixtures/dashboard-matches.json
D	projecten/Python_Course/public/projects/sports-dashboard/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/sports-dashboard/starter/pyproject.toml
D	projecten/Python_Course/public/projects/sports-dashboard/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/sports-dashboard/starter/src/sports_dashboard/__init__.py
D	projecten/Python_Course/public/projects/sports-dashboard/starter/src/sports_dashboard/domain.py
D	projecten/Python_Course/public/projects/sports-dashboard/starter/src/sports_dashboard/metrics.py
D	projecten/Python_Course/public/projects/sports-dashboard/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/sports-dashboard/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/sports-predictor/sports-predictor.zip
D	projecten/Python_Course/public/projects/sports-predictor/starter/.gitignore
D	projecten/Python_Course/public/projects/sports-predictor/starter/README.md
D	projecten/Python_Course/public/projects/sports-predictor/starter/fixtures/historical-matches.json
D	projecten/Python_Course/public/projects/sports-predictor/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/sports-predictor/starter/pyproject.toml
D	projecten/Python_Course/public/projects/sports-predictor/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/sports-predictor/starter/src/sports_predictor/__init__.py
D	projecten/Python_Course/public/projects/sports-predictor/starter/src/sports_predictor/domain.py
D	projecten/Python_Course/public/projects/sports-predictor/starter/src/sports_predictor/features.py
D	projecten/Python_Course/public/projects/sports-predictor/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/sports-predictor/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/sports-table/sports-table.zip
D	projecten/Python_Course/public/projects/sports-table/starter/.gitignore
D	projecten/Python_Course/public/projects/sports-table/starter/README.md
D	projecten/Python_Course/public/projects/sports-table/starter/fixtures/matches.json
D	projecten/Python_Course/public/projects/sports-table/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/sports-table/starter/pyproject.toml
D	projecten/Python_Course/public/projects/sports-table/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/sports-table/starter/src/sports_table/__init__.py
D	projecten/Python_Course/public/projects/sports-table/starter/src/sports_table/domain.py
D	projecten/Python_Course/public/projects/sports-table/starter/src/sports_table/standings.py
D	projecten/Python_Course/public/projects/sports-table/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/sports-table/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/word-insight/starter/.gitignore
D	projecten/Python_Course/public/projects/word-insight/starter/README.md
D	projecten/Python_Course/public/projects/word-insight/starter/fixtures/sample.json
D	projecten/Python_Course/public/projects/word-insight/starter/fixtures/text-cases.json
D	projecten/Python_Course/public/projects/word-insight/starter/pyproject.toml
D	projecten/Python_Course/public/projects/word-insight/starter/scripts/verify_project.py
D	projecten/Python_Course/public/projects/word-insight/starter/src/word_insight/__init__.py
D	projecten/Python_Course/public/projects/word-insight/starter/src/word_insight/analytics.py
D	projecten/Python_Course/public/projects/word-insight/starter/src/word_insight/domain.py
D	projecten/Python_Course/public/projects/word-insight/starter/tests/test_acceptance_contract.py
D	projecten/Python_Course/public/projects/word-insight/starter/tests/test_starter.py
D	projecten/Python_Course/public/projects/word-insight/word-insight.zip
D	projecten/Python_Course/screenshots/assessment-desktop.png
D	projecten/Python_Course/screenshots/assessment-mobile.png
D	projecten/Python_Course/screenshots/assessment-narrow.png
D	projecten/Python_Course/screenshots/assessment-tablet.png
D	projecten/Python_Course/screenshots/certifications-desktop.png
D	projecten/Python_Course/screenshots/certifications-mobile.png
D	projecten/Python_Course/screenshots/certifications-narrow.png
D	projecten/Python_Course/screenshots/certifications-tablet.png
D	projecten/Python_Course/screenshots/course-map-desktop.png
D	projecten/Python_Course/screenshots/course-map-mobile.png
D	projecten/Python_Course/screenshots/course-map-narrow.png
D	projecten/Python_Course/screenshots/course-map-tablet.png
D	projecten/Python_Course/screenshots/lesson-desktop.png
D	projecten/Python_Course/screenshots/lesson-mobile.png
D	projecten/Python_Course/screenshots/lesson-narrow.png
D	projecten/Python_Course/screenshots/lesson-tablet.png
D	projecten/Python_Course/screenshots/progress-desktop.png
D	projecten/Python_Course/screenshots/progress-mobile.png
D	projecten/Python_Course/screenshots/progress-narrow.png
D	projecten/Python_Course/screenshots/progress-tablet.png
D	projecten/Python_Course/screenshots/project-workspace-desktop.png
D	projecten/Python_Course/screenshots/project-workspace-mobile.png
D	projecten/Python_Course/screenshots/project-workspace-narrow.png
D	projecten/Python_Course/screenshots/project-workspace-tablet.png
D	projecten/Python_Course/screenshots/projects-desktop.png
D	projecten/Python_Course/screenshots/projects-mobile.png
D	projecten/Python_Course/screenshots/projects-narrow.png
D	projecten/Python_Course/screenshots/projects-tablet.png
D	projecten/Python_Course/screenshots/settings-desktop.png
D	projecten/Python_Course/screenshots/settings-mobile.png
D	projecten/Python_Course/screenshots/settings-narrow.png
D	projecten/Python_Course/screenshots/settings-tablet.png
D	projecten/Python_Course/screenshots/today-desktop.png
D	projecten/Python_Course/screenshots/today-mobile.png
D	projecten/Python_Course/screenshots/today-narrow.png
D	projecten/Python_Course/screenshots/today-tablet.png
D	projecten/Python_Course/scripts/generate_project_starters.py
D	projecten/Python_Course/scripts/validate_project_starters.py
D	projecten/Python_Course/src/App.tsx
D	projecten/Python_Course/src/app/navigation.ts
D	projecten/Python_Course/src/checker/checker-client.ts
D	projecten/Python_Course/src/checker/checker.worker.ts
D	projecten/Python_Course/src/checker/feedback.ts
D	projecten/Python_Course/src/checker/harness.ts
D	projecten/Python_Course/src/checker/worker-protocol.ts
D	projecten/Python_Course/src/components/layout/CourseShell.tsx
D	projecten/Python_Course/src/components/layout/PageHeader.tsx
D	projecten/Python_Course/src/components/layout/Sidebar.tsx
D	projecten/Python_Course/src/components/lesson/LessonRunner.tsx
D	projecten/Python_Course/src/components/lesson/ResourceLinks.tsx
D	projecten/Python_Course/src/components/lesson/exercise-brief.ts
D	projecten/Python_Course/src/components/progress/ActivityHeatmap.tsx
D	projecten/Python_Course/src/components/progress/ProgressBar.tsx
D	projecten/Python_Course/src/components/progress/StatTile.tsx
D	projecten/Python_Course/src/content/assessments.ts
D	projecten/Python_Course/src/content/catalog.ts
D	projecten/Python_Course/src/content/catalog/expanded-catalog.ts
D	projecten/Python_Course/src/content/certifications.ts
D	projecten/Python_Course/src/content/diagnostic.ts
D	projecten/Python_Course/src/content/exercises.ts
D	projecten/Python_Course/src/content/professional-exercises.ts
D	projecten/Python_Course/src/content/projects.ts
D	projecten/Python_Course/src/content/resources.ts
D	projecten/Python_Course/src/content/validate-content.ts
D	projecten/Python_Course/src/domain/course-types.ts
D	projecten/Python_Course/src/domain/progress-types.ts
D	projecten/Python_Course/src/main.tsx
D	projecten/Python_Course/src/pages/AssessmentPage.tsx
D	projecten/Python_Course/src/pages/CertificationsPage.tsx
D	projecten/Python_Course/src/pages/CourseMapPage.tsx
D	projecten/Python_Course/src/pages/LessonPage.tsx
D	projecten/Python_Course/src/pages/PracticePage.tsx
D	projecten/Python_Course/src/pages/ProgressPage.tsx
D	projecten/Python_Course/src/pages/ProjectWorkspacePage.tsx
D	projecten/Python_Course/src/pages/ProjectsPage.tsx
D	projecten/Python_Course/src/pages/ResourcesPage.tsx
D	projecten/Python_Course/src/pages/SettingsPage.tsx
D	projecten/Python_Course/src/pages/TodayPage.tsx
D	projecten/Python_Course/src/state/CourseProvider.tsx
D	projecten/Python_Course/src/state/adaptive-review.ts
D	projecten/Python_Course/src/state/certification-readiness.ts
D	projecten/Python_Course/src/state/course-migrations.ts
D	projecten/Python_Course/src/state/course-reducer.ts
D	projecten/Python_Course/src/state/course-storage.ts
D	projecten/Python_Course/src/state/project-progress.ts
D	projecten/Python_Course/src/state/selectors.ts
D	projecten/Python_Course/src/state/streaks.ts
D	projecten/Python_Course/src/styles/globals.css
D	projecten/Python_Course/src/test/adaptive-review.test.ts
D	projecten/Python_Course/src/test/content-validation.test.ts
D	projecten/Python_Course/src/test/exercise-brief.test.ts
D	projecten/Python_Course/src/test/state-v2.test.ts
D	projecten/Python_Course/src/test/storage-feedback.test.ts
D	projecten/Python_Course/src/test/streaks.test.ts
D	projecten/Python_Course/src/vite-env.d.ts
D	projecten/Python_Course/test.py
D	projecten/Python_Course/tests/e2e/course.spec.ts
D	projecten/Python_Course/tests/e2e/lesson-checker.spec.ts
D	projecten/Python_Course/tsconfig.app.json
D	projecten/Python_Course/tsconfig.json
D	projecten/Python_Course/tsconfig.node.json
D	projecten/Python_Course/vite.config.ts
D	projecten/Python_Course/vitest.config.ts
D	projecten/Siteroast
A	projecten/Tokenizer-Lab/uv.lock
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/NAudio.Asio.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/NAudio.Core.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/NAudio.Midi.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/NAudio.Wasapi.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/NAudio.WinForms.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/NAudio.WinMM.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/NAudio.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.Diagnostics.deps.json
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.Diagnostics.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.Diagnostics.pdb
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.Diagnostics.runtimeconfig.json
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.deps.json
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.pdb
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/bin/Debug/net8.0-windows/Spreek.runtimeconfig.json
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/.NETCoreApp,Version=v8.0.AssemblyAttributes.cs
R100	projecten/Marketing/youtube/content/videos/ai-privacy-switch/renders/.gitkeep	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.D.754A36E9.Up2Date
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.assets.cache
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.csproj.AssemblyReference.cache
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.csproj.CoreCompileInputs.cache
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.csproj.FileListAbsolute.txt
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.genruntimeconfig.cache
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.pdb
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/Spreek.Diagnostics.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/ref/Spreek.Diagnostics.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Debug/net8.0-windows/refint/Spreek.Diagnostics.dll
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Spreek.Diagnostics.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Spreek.Diagnostics.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/Spreek.Diagnostics.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/project.assets.json
A	projecten/Whispr-Flow/src/Spreek.Diagnostics/obj/project.nuget.cache
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/NAudio.Asio.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/NAudio.Core.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/NAudio.Midi.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/NAudio.Wasapi.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/NAudio.WinForms.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/NAudio.WinMM.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/NAudio.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/Spreek.deps.json
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/Spreek.dll
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/Spreek.pdb
A	projecten/Whispr-Flow/src/Spreek/bin/Debug/net8.0-windows/Spreek.runtimeconfig.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/.NETCoreApp,Version=v8.0.AssemblyAttributes.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/App.baml
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/App.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/FlowBarWindow.baml
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/FlowBarWindow.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/MainWindow.baml
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/MainWindow.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.csproj.AssemblyReference.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.csproj.CoreCompileInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.csproj.FileListAbsolute.txt
R100	projecten/Marketing/youtube/content/videos/full-length-template/renders/.gitkeep	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.csproj.Up2Date
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.dll
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.g.resources
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.genruntimeconfig.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.pdb
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_1hr4ofsu_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_1hr4ofsu_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_1hr4ofsu_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_1hr4ofsu_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_1hr4ofsu_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_1hr4ofsu_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2f2qccqi_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2f2qccqi_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2f2qccqi_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2f2qccqi_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2f2qccqi_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2f2qccqi_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2fhchkwh_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2fhchkwh_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2fhchkwh_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2fhchkwh_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2fhchkwh_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_2fhchkwh_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3m15aspk_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3m15aspk_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3m15aspk_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3m15aspk_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3m15aspk_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3m15aspk_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3tpqzyg5_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3tpqzyg5_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3tpqzyg5_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3tpqzyg5_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3tpqzyg5_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_3tpqzyg5_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_50cdijq5_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_50cdijq5_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_50cdijq5_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_50cdijq5_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_50cdijq5_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_50cdijq5_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_5ctuoshj_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_5ctuoshj_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_5ctuoshj_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_5ctuoshj_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_5ctuoshj_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_5ctuoshj_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_MarkupCompile.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_acbijpie_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_acbijpie_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_acbijpie_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_acbijpie_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_acbijpie_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_acbijpie_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_arjgcnd3_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_arjgcnd3_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_arjgcnd3_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_arjgcnd3_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_arjgcnd3_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_arjgcnd3_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_c2m24b10_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_c2m24b10_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_c2m24b10_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_c2m24b10_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_c2m24b10_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_c2m24b10_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_cn0zpjly_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_cn0zpjly_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_cn0zpjly_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_cn0zpjly_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_cn0zpjly_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_cn0zpjly_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dq43ix0x_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dq43ix0x_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dq43ix0x_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dq43ix0x_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dq43ix0x_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dq43ix0x_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dra01ssp_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dra01ssp_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dra01ssp_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dra01ssp_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dra01ssp_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_dra01ssp_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_emzec3pa_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_emzec3pa_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_emzec3pa_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_emzec3pa_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_emzec3pa_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_emzec3pa_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_eppjdhnb_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_eppjdhnb_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_eppjdhnb_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_eppjdhnb_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_eppjdhnb_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_eppjdhnb_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gmbw2zfs_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gmbw2zfs_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gmbw2zfs_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gmbw2zfs_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gmbw2zfs_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gmbw2zfs_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gr3hehdo_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gr3hehdo_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gr3hehdo_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gr3hehdo_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gr3hehdo_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_gr3hehdo_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_hasqr5u2_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_hasqr5u2_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_hasqr5u2_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_hasqr5u2_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_hasqr5u2_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_hasqr5u2_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_khybdanw_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_khybdanw_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_khybdanw_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_khybdanw_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_khybdanw_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_khybdanw_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_li4uhg1l_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_li4uhg1l_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_li4uhg1l_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_li4uhg1l_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_li4uhg1l_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_li4uhg1l_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_lya01oyt_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_lya01oyt_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_lya01oyt_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_lya01oyt_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_lya01oyt_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_lya01oyt_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_m33qhu1l_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_m33qhu1l_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_m33qhu1l_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_m33qhu1l_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_m33qhu1l_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_m33qhu1l_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_makwpukb_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_makwpukb_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_makwpukb_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_makwpukb_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_makwpukb_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_makwpukb_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_nezdo4vf_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_nezdo4vf_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_nezdo4vf_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_nezdo4vf_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_nezdo4vf_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_nezdo4vf_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_o3rrs5xd_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_o3rrs5xd_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_o3rrs5xd_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_o3rrs5xd_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_o3rrs5xd_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_o3rrs5xd_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_q1osztbn_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_q1osztbn_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_q1osztbn_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_q1osztbn_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_q1osztbn_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_q1osztbn_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_si5zzf1o_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_si5zzf1o_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_si5zzf1o_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_si5zzf1o_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_si5zzf1o_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_si5zzf1o_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_w4atyj33_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_w4atyj33_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_w4atyj33_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_w4atyj33_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_w4atyj33_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_w4atyj33_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_yulofaos_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_yulofaos_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_yulofaos_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_yulofaos_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_yulofaos_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_yulofaos_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_zuik3tol_wpftmp.AssemblyInfo.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_zuik3tol_wpftmp.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_zuik3tol_wpftmp.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_zuik3tol_wpftmp.GlobalUsings.g.cs
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_zuik3tol_wpftmp.assets.cache
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Spreek_zuik3tol_wpftmp.sourcelink.json
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/Themes/Theme.baml
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/ref/Spreek.dll
A	projecten/Whispr-Flow/src/Spreek/obj/Debug/net8.0-windows/refint/Spreek.dll
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_2f2qccqi_wpftmp.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_2f2qccqi_wpftmp.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_2f2qccqi_wpftmp.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_50cdijq5_wpftmp.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_50cdijq5_wpftmp.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_50cdijq5_wpftmp.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_hasqr5u2_wpftmp.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_hasqr5u2_wpftmp.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_hasqr5u2_wpftmp.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_li4uhg1l_wpftmp.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_li4uhg1l_wpftmp.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_li4uhg1l_wpftmp.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_m33qhu1l_wpftmp.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_m33qhu1l_wpftmp.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_m33qhu1l_wpftmp.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_o3rrs5xd_wpftmp.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_o3rrs5xd_wpftmp.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_o3rrs5xd_wpftmp.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_si5zzf1o_wpftmp.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_si5zzf1o_wpftmp.csproj.nuget.g.props
A	projecten/Whispr-Flow/src/Spreek/obj/Spreek_si5zzf1o_wpftmp.csproj.nuget.g.targets
A	projecten/Whispr-Flow/src/Spreek/obj/project.assets.json
A	projecten/Whispr-Flow/src/Spreek/obj/project.nuget.cache
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/CoverletSourceRootsMapping_Spreek.Tests
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.TestPlatform.AdapterUtilities.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.TestPlatform.CommunicationUtilities.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.TestPlatform.CoreUtilities.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.TestPlatform.CrossPlatEngine.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.TestPlatform.PlatformAbstractions.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.TestPlatform.Utilities.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.CodeCoverage.Shim.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.TestPlatform.Common.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.TestPlatform.MSTest.TestAdapter.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.TestPlatform.MSTestAdapter.PlatformServices.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.TestPlatform.ObjectModel.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.TestPlatform.TestFramework.Extensions.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.TestPlatform.TestFramework.Extensions.xml
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Microsoft.VisualStudio.TestPlatform.TestFramework.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NAudio.Asio.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NAudio.Core.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NAudio.Midi.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NAudio.Wasapi.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NAudio.WinForms.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NAudio.WinMM.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NAudio.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Newtonsoft.Json.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/NuGet.Frameworks.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.Tests.deps.json
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.Tests.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.Tests.pdb
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.Tests.runtimeconfig.json
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.deps.json
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.pdb
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/Spreek.runtimeconfig.json
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/cs/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/cs/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/cs/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/cs/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/cs/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/cs/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/de/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/de/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/de/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/de/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/de/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/de/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/es/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/es/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/es/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/es/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/es/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/es/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/fr/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/fr/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/fr/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/fr/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/fr/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/fr/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/it/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/it/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/it/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/it/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/it/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/it/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ja/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ja/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ja/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ja/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ja/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ja/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ko/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ko/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ko/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ko/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ko/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ko/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pl/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pl/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pl/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pl/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pl/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pl/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pt-BR/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pt-BR/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pt-BR/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pt-BR/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pt-BR/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/pt-BR/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ru/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ru/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ru/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ru/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ru/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/ru/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/testhost.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/tr/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/tr/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/tr/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/tr/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/tr/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/tr/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hans/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hans/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hans/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hans/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hans/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hans/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hant/Microsoft.TestPlatform.CommunicationUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hant/Microsoft.TestPlatform.CoreUtilities.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hant/Microsoft.TestPlatform.CrossPlatEngine.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hant/Microsoft.VisualStudio.TestPlatform.Common.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hant/Microsoft.VisualStudio.TestPlatform.ObjectModel.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/bin/Debug/net8.0-windows/zh-Hant/Microsoft.VisualStudio.TestPlatform.TestFramework.resources.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/.NETCoreApp,Version=v8.0.AssemblyAttributes.cs
R100	projecten/Marketing/youtube/research/analysis/.gitkeep	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.T.D4320ADF.Up2Date
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.AssemblyInfo.cs
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.AssemblyInfoInputs.cache
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.GeneratedMSBuildEditorConfig.editorconfig
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.GlobalUsings.g.cs
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.assets.cache
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.csproj.AssemblyReference.cache
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.csproj.CoreCompileInputs.cache
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.csproj.FileListAbsolute.txt
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.genruntimeconfig.cache
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.pdb
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/Spreek.Tests.sourcelink.json
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/ref/Spreek.Tests.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Debug/net8.0-windows/refint/Spreek.Tests.dll
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Spreek.Tests.csproj.nuget.dgspec.json
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Spreek.Tests.csproj.nuget.g.props
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/Spreek.Tests.csproj.nuget.g.targets
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/project.assets.json
A	projecten/Whispr-Flow/tests/Spreek.Tests/obj/project.nuget.cache
D	projecten/_codex_bridge_research/agentify
D	projecten/_codex_bridge_research/control
D	projecten/_codex_bridge_research/meta.mjs
D	projecten/_codex_bridge_research/miuuyy
D	projecten/_codex_bridge_research/oracle
D	projecten/agent-sentinel-windows-research/DESIGN.md
D	projecten/agent-sentinel-windows-research/PRD.md
D	projecten/agent-sentinel-windows-research/PRODUCT.md
D	projecten/agent-sentinel-windows-research/README.md
D	projecten/agent-sentinel-windows-research/research-spec.md
R083	projecten/Passcraft/.gitignore	projecten/larp-dashboard/.gitignore
A	projecten/larp-dashboard/DashLab-debug.apk
A	projecten/larp-dashboard/README.txt
A	projecten/larp-dashboard/app/build.gradle
A	projecten/larp-dashboard/app/src/main/AndroidManifest.xml
A	projecten/larp-dashboard/app/src/main/assets/app.css
A	projecten/larp-dashboard/app/src/main/assets/app.js
A	projecten/larp-dashboard/app/src/main/assets/index.html
A	projecten/larp-dashboard/app/src/main/assets/model.js
A	projecten/larp-dashboard/app/src/main/java/com/dashlab/demo/MainActivity.java
A	projecten/larp-dashboard/app/src/main/res/drawable/icon_amazon.xml
A	projecten/larp-dashboard/app/src/main/res/drawable/icon_dashlab.xml
A	projecten/larp-dashboard/app/src/main/res/drawable/icon_phantom.xml
A	projecten/larp-dashboard/app/src/main/res/drawable/icon_shopify.xml
A	projecten/larp-dashboard/app/src/main/res/drawable/icon_stripe.xml
A	projecten/larp-dashboard/app/src/main/res/drawable/icon_tiktok.xml
A	projecten/larp-dashboard/app/src/main/res/drawable/icon_youtube.xml
A	projecten/larp-dashboard/build.gradle
A	projecten/larp-dashboard/gradle.properties
A	projecten/larp-dashboard/gradle/wrapper/gradle-wrapper.jar
R100	projecten/Passcraft/gradle/wrapper/gradle-wrapper.properties	projecten/larp-dashboard/gradle/wrapper/gradle-wrapper.properties
R098	projecten/Passcraft/gradlew	projecten/larp-dashboard/gradlew
R094	projecten/Passcraft/gradlew.bat	projecten/larp-dashboard/gradlew.bat
A	projecten/larp-dashboard/settings.gradle
A	projecten/larp-dashboard/tests/model.test.js
A	projecten/larp-dashboard/tests/receive.test.js
D	projecten/magis-flow/.gitignore
D	projecten/magis-flow/PRODUCT.md
D	projecten/magis-flow/package.json
D	projecten/magis-flow/public/model.js
D	projecten/magis-flow/server.js
D	projecten/news/.gitignore
D	projecten/news/README.md
D	projecten/news/app.js
D	projecten/news/docs/architecture.md
D	projecten/news/docs/mvp-plan.md
D	projecten/news/docs/product-spec.md
D	projecten/news/docs/research.md
D	projecten/news/index.html
D	projecten/news/package-lock.json
D	projecten/news/package.json
D	projecten/news/screenshots/home-desktop.png
D	projecten/news/screenshots/home-mobile.png
D	projecten/news/server.mjs
D	projecten/news/smoke.spec.mjs
D	projecten/news/styles.css
A	screenshots/larp-dashboard/activity-check.png
A	screenshots/larp-dashboard/amazon-check.png
A	screenshots/larp-dashboard/amazon-edit-check.png
A	screenshots/larp-dashboard/amazon-final-check.png
A	screenshots/larp-dashboard/amazon-live-check.png
A	screenshots/larp-dashboard/amazon-saved-check.png
A	screenshots/larp-dashboard/baseline-check.png
A	screenshots/larp-dashboard/chooser-check.png
A	screenshots/larp-dashboard/chooser-new-check.png
A	screenshots/larp-dashboard/edit-check.png
A	screenshots/larp-dashboard/final-shop-check.png
A	screenshots/larp-dashboard/menu-check.png
A	screenshots/larp-dashboard/menu-updated-check.png
A	screenshots/larp-dashboard/migration-check.png
A	screenshots/larp-dashboard/persistence-check.png
A	screenshots/larp-dashboard/phantom-1.3.png
A	screenshots/larp-dashboard/phantom-activity-check.png
A	screenshots/larp-dashboard/phantom-back-list-check.png
A	screenshots/larp-dashboard/phantom-back-wallet-check.png
A	screenshots/larp-dashboard/phantom-check.png
A	screenshots/larp-dashboard/phantom-receive-1.3.png
A	screenshots/larp-dashboard/phantom-receive-eth-check.png
A	screenshots/larp-dashboard/phantom-receive-saved-check.png
A	screenshots/larp-dashboard/phantom-reopen-check.png
A	screenshots/larp-dashboard/phantom-select-check.png
A	screenshots/larp-dashboard/phantom-small-check.png
A	screenshots/larp-dashboard/phantom-swap-check.png
A	screenshots/larp-dashboard/phantom-swapped-check.png
A	screenshots/larp-dashboard/phantom-updated-check.png
A	screenshots/larp-dashboard/phantom-validation-check.png
A	screenshots/larp-dashboard/research/phantom/deposit-sequential.png
A	screenshots/larp-dashboard/research/phantom/scout-deposit.png
A	screenshots/larp-dashboard/research/phantom/scout-portfolio.png
A	screenshots/larp-dashboard/research/phantom/scout-swap.png
A	screenshots/larp-dashboard/research/phantom/scout-withdraw.png
A	screenshots/larp-dashboard/research/phantom/swap-sequential.png
A	screenshots/larp-dashboard/research/phantom/withdraw-sequential.png
A	screenshots/larp-dashboard/research/shopify/analytics-sequence.png
A	screenshots/larp-dashboard/research/shopify/contact.png
A	screenshots/larp-dashboard/research/shopify/scout.png
A	screenshots/larp-dashboard/research/youtube-studio/analytics-scout-01.jpg
A	screenshots/larp-dashboard/research/youtube-studio/analytics-scout-02.jpg
A	screenshots/larp-dashboard/research/youtube-studio/analytics-scout-03.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-01.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-02.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-03.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-04.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-05.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-06.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-07.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-08.jpg
A	screenshots/larp-dashboard/research/youtube-studio/carousel-sequence-09.jpg
A	screenshots/larp-dashboard/research/youtube-studio/full-scout-01.jpg
A	screenshots/larp-dashboard/research/youtube-studio/full-scout-02.jpg
A	screenshots/larp-dashboard/research/youtube-studio/full-scout-03.jpg
A	screenshots/larp-dashboard/research/youtube-studio/full-scout-04.jpg
A	screenshots/larp-dashboard/research/youtube-studio/full-scout-05.jpg
A	screenshots/larp-dashboard/research/youtube-studio/full-scout-06.jpg
A	screenshots/larp-dashboard/research/youtube-studio/scout-0-75s.jpg
A	screenshots/larp-dashboard/research/youtube-studio/transition-781-786.jpg
A	screenshots/larp-dashboard/shop-check.png
A	screenshots/larp-dashboard/shop-edited-check.png
A	screenshots/larp-dashboard/shop-regression-check.png
A	screenshots/larp-dashboard/shop-updated-check.png
A	screenshots/larp-dashboard/shop-upgrade-check.png
A	screenshots/larp-dashboard/shopify-1.3.png
A	screenshots/larp-dashboard/shopify-analytics-1.3.png
A	screenshots/larp-dashboard/shopify-edit-check.png
A	screenshots/larp-dashboard/shopify-edited-1.3.png
A	screenshots/larp-dashboard/shopify-input-check.png
A	screenshots/larp-dashboard/stripe-balance-check.png
A	screenshots/larp-dashboard/stripe-check.png
A	screenshots/larp-dashboard/stripe-edit-check.png
A	screenshots/larp-dashboard/stripe-range-check.png
A	screenshots/larp-dashboard/stripe-saved-check.png
A	screenshots/larp-dashboard/test-chooser.png
A	screenshots/larp-dashboard/test-menu.png
A	screenshots/larp-dashboard/tiktok-check.png
A	screenshots/larp-dashboard/tiktok-edit-check.png
A	screenshots/larp-dashboard/tiktok-narrow-check.png
A	screenshots/larp-dashboard/tiktok-return-check.png
A	screenshots/larp-dashboard/tiktok-saved-check.png
A	screenshots/larp-dashboard/upgrade-check-2.png
A	screenshots/larp-dashboard/upgrade-check.png
A	screenshots/larp-dashboard/wallet-edit-check.png
A	screenshots/larp-dashboard/wallet-saved-check.png
A	screenshots/larp-dashboard/wallet-send-check.png
A	screenshots/larp-dashboard/wallet-sent-check.png
A	screenshots/larp-dashboard/youtube-1.3.png
A	screenshots/larp-dashboard/youtube-check.png
A	screenshots/larp-dashboard/youtube-edit-1.3.png
A	screenshots/larp-dashboard/youtube-edit-check.png
A	screenshots/larp-dashboard/youtube-edit-updated-check.png
A	screenshots/larp-dashboard/youtube-edited-1.3.png
A	screenshots/larp-dashboard/youtube-range-check.png
A	screenshots/larp-dashboard/youtube-saved-1.3.png
A	screenshots/larp-dashboard/youtube-saved-check.png
A	screenshots/larp-dashboard/youtube-swipe-1.3.png
A	screenshots/larp-dashboard/youtube-updated-check.png
A	screenshots/larp-dashboard/youtube-week-check.png
```

Submodule pointer details:

```diff
diff --git a/WebsiteMagisData b/WebsiteMagisData
index f230ea6..e4565a6 160000
--- a/WebsiteMagisData
+++ b/WebsiteMagisData
@@ -1 +1 @@
-Subproject commit f230ea6d5e01160ff4c0fbe7afa956a52648d825
+Subproject commit e4565a655e70c5349c0f1bf5c2d01b980b66c706
```

Text-file diffs:

```diff
diff --git a/.agents/skills/device-switch-recieve/SKILL.md b/.agents/skills/device-switch-recieve/SKILL.md
index 0c3ee89..5ae9200 100644
--- a/.agents/skills/device-switch-recieve/SKILL.md
+++ b/.agents/skills/device-switch-recieve/SKILL.md
@@ -18,6 +18,6 @@ Use this when receiving the shared Codex workspace on a laptop or desktop, or wh
 
-- Include the Codex root, nested Git repositories, and submodules. Check `.git` files as well as `.git` directories, and use `git submodule status --recursive` to find nested checkouts.
-- Inspect each repository's branch, upstream, and working-tree status before updating it. Fetch remotes, then fast-forward only a clean branch with a known upstream.
-- If a checkout is dirty, fetch but leave its working tree and branch untouched. If it is detached, fetch but do not guess a branch or move a submodule away from its pinned commit.
-- Do not reset, stash, overwrite, or initialize into an existing non-empty folder. Report any checkout that could not be advanced and why.
+- Inventory the Codex root, nested Git repositories, worktrees, and submodules. Check both `.git` files and directories, and use `git submodule status --recursive`. Distinguish local checkouts from configured submodules that have no worktree; do not initialize missing submodules unless the user asks to restore them.
+- When the user asks for every repo, include every actual checkout under the workspace. For a specifically requested GitHub repo that is not present, verify its owner/name and clone it into the workspace's established project area only when the destination does not exist.
+- Inspect each checkout's branch, upstream, and working-tree status before updating it. Fetch remotes, then fast-forward clean branches with a known upstream. If a dirty checkout must be updated because the user explicitly asked, compare incoming paths with all tracked and untracked local changes first; fast-forward only when they do not overlap.
+- If a checkout is detached, fetch but do not guess a branch or move a submodule away from its pinned commit. Do not reset, stash, overwrite, or clone into an existing non-empty folder. Report any checkout that could not be advanced and why.
 
@@ -26,3 +26,3 @@ Use this when receiving the shared Codex workspace on a laptop or desktop, or wh
 - Check the current project registry first and avoid registering a workspace twice. Keep the Codex root project if it already exists.
-- Register the important workspaces, not every repository: Luna at `projecten/calorie-tracker-android`, Ollo at `projecten/Ollo`, the main MagisData site at `Website`, N-Lang at `projecten/N-Lang`, and the dad website at `klanten/WebsitePapa2` when those paths exist.
+- By default, register the important workspaces: Luna at `projecten/calorie-tracker-android`, Ollo at `projecten/Ollo`, the main MagisData site at `Website`, N-Lang at `projecten/N-Lang`, and the dad website at `klanten/WebsitePapa2` when those paths exist. If the user asks to link every repo, register each existing Git checkout as its own project and use a clear title that matches its remote. Do not register missing submodule paths.
 - Verify each registered workspace resolves to the shared Kennis directory and can read `Kennis/01-navigation.md`. Leave automatic pulling disabled unless the user asks for it.
diff --git a/AGENTS.md b/AGENTS.md
index 86bf584..76bfdb7 100644
--- a/AGENTS.md
+++ b/AGENTS.md
@@ -20,2 +20,10 @@
 
+## Verification and quality
+
+- **Prove the change works**: Define success criteria before implementation and use the project's existing verification commands and harnesses. Run the relevant code and, when practical, exercise changed flows as a user. Choose checks that can actually fail when the intended behavior is broken; include meaningful edge cases and failure paths. Capture useful evidence such as test output, logs, traces, or screenshots.
+- **Find failures early**: For bugs and non-trivial behavior, when practical, first reproduce the issue or write a meaningful test that fails for the right reason. Fix the cause, rerun the failing check and relevant regression checks, and investigate unexpected results. Do not introduce a failure merely to satisfy this rule.
+- **Check critical properties**: Identify important invariants, state transitions, concurrency, ordering, security, or data integrity risks affected by a change. Use property-based tests or fuzzing when they add value. For high-cost or poorly covered critical behavior, consider a formal model and check it with an appropriate tool such as TLA+ or Kani; state the model's assumptions and limits. Do not claim formal proof when only tests or an unchecked diagram were used.
+- **Evidence over abstract review**: Ground review findings in a failing test, reproduction, runtime evidence, or a concrete code path. Label unverified risks clearly; avoid unsupported style and speculative YAGNI findings. Reuse or improve a project verification harness when it will make repeated checks more reliable.
+- **Report honestly**: Before calling work complete, report the checks run, their outcomes, relevant evidence, and any failures, blockers, or important gaps. If a check cannot be run, say why and do not imply it passed. Scale verification to the change and its risk; avoid unnecessary tests or tooling for trivial changes.
+
 ## Additional Rules
@@ -64,2 +72,2 @@ astra: @astra.md
 ## Design Systems
-Dont mix up design systems. For example you shouldn't use the design system of the website as context for a completely different stand alone project. So dont even read it. Keep the design original you dont have to check the other thing to avoid similarities but just dont use it search on your own.
\ No newline at end of file
+Dont mix up design systems. For example you shouldn't use the design system of the website as context for a completely different stand alone project. So dont even read it. Keep the design original you dont have to check the other thing to avoid similarities but just dont use it search on your own.
diff --git a/Kennis/company/ollo/BACKLOG.md b/Kennis/company/ollo/BACKLOG.md
index 00f8daf..2a27f57 100644
--- a/Kennis/company/ollo/BACKLOG.md
+++ b/Kennis/company/ollo/BACKLOG.md
@@ -2,3 +2,3 @@
 title: Ollo launch and future-work backlog
-updated: 2026-10-19
+updated: 2026-10-20
 type: project
@@ -11,2 +11,10 @@ One place for unfinished work. Completed work and detailed evidence remain in [[
 
+## Active work - 20 October
+
+Today's full authorized objective and evidence checklist are in [[PRODUCT-WORK-2026-10-20]]. The target is a testable APK by approximately 22:00 Amsterdam, with a five-hour build/testing reserve. The overnight agreement below is historical.
+
+The latest 0.4.2 test APK adds custom purposes/finish cues, improved check-in/return actions, contextual offline suggestions and opt-in local reminders to 0.4.0's personalized setup, Android-derived estimates, fixes, swipes, backup/restore and widget. 157 JVM tests, 150 native checks in 21 normal/200% cases, 13 package checks and 16 KB alignment pass; lint has zero errors. [[PRODUCT-WORK-2026-10-20]] records exact identity, failures, limits and cleanup. Five groups remain active: exercise/task unlocks, expanded/custom quizzes and optional recall, Shorts/Reels, website filtering and Pro cosmetics. The full goal remains active.
+
+Parent USP/Pro direction is recorded in [[USP-ONBOARDING-RESEARCH-2026-10-20]]. No commit, push, production signing, live billing configuration or publication is authorized by the current work.
+
 ## Overnight agreement
@@ -18,5 +26,5 @@ One place for unfinished work. Completed work and detailed evidence remain in [[
 
-## Reported bugs: dedicated follow-up, not silently fixed
+## Reported bugs: dedicated reliability follow-up
 
-Owner reported these on 18 October; device, OS and exact APK have not yet been recorded. No new reproduction or fix is claimed. Owner asked to retain these for later while preparing the build. Earlier scoped emulator passes do not disprove these reports.
+Owner reported these on 18 October; device, OS and exact APK have not yet been recorded. Daniel authorized the reliability follow-up on 19 October using Android Studio's emulator. Scoped reproductions, fixes and a debug APK are recorded in [[BLOCKING-RELIABILITY-2026-10-19]]. Physical-device confirmation remains open.
 
@@ -24,6 +32,6 @@ Owner reported these on 18 October; device, OS and exact APK have not yet been r
 |---|---|---|
-| BUG-01 | Public-launch blocker; reported, deferred | App starts behind the quiz: a sliver is visible and audio already plays. Record the tested app/version, cold/warm start, media state and overlay geometry; assess what Android can actually prevent before promising silent/instant blocking. |
-| BUG-02 | Public-launch blocker; reported, deferred | Pulling down notifications during a 10-minute pause exposes the blocked app for about a second; repeated use can keep it usable until another action triggers blocking. Reproduce shade open/close repeatedly with a real fixed pause, including playback and no-touch periods. |
-| BUG-03 | High; reported, deferred | Volume-down or another hardware-button action exits the quiz. Verify volume panel/system-window transitions, quiz progress and whether access was granted. |
-| BUG-04 | High; reported, deferred | An action inside an already opened app sometimes retriggers the quiz. Record foreground transitions, app activity, existing grant expiry and quiz state; distinguish an expired grant from an unintended new quiz. |
+| BUG-01 | Scoped fix verified; physical launch blocker open | Foreground-media playback behind the quiz reproduced; hosting the opaque gate in Ollo pauses the target activity. Normal/200% text and rotation pass. Original sliver did not reproduce; owner-device geometry and apps with background playback still need acceptance. No silent/instant-launch guarantee. |
+| BUG-02 | Reproduced and fixed on API36; physical confirmation open | SystemUI panel events incorrectly removed protection. Twelve shade cycles preserve the real 10-minute pause, original deadline and paused target; Android panels remain usable. Confirm on the reported device/OEM. |
+| BUG-03 | Volume/Back fix verified; other hardware open | Volume controls preserve quiz progress and protection; Back goes Home without granting access. Normal/200% text and rotation pass. Confirm the owner's other hardware-button actions. |
+| BUG-04 | Specific retrigger reproduced and fixed; owner confirmation open | SystemUI context loss stopped refreshing the active grant; a native in-app dialog after 132 quiet seconds retriggered the quiz on baseline. The final APK preserves the intended app and grant through this case. Other causes and the original app/device remain unverified. |
 
@@ -38,2 +46,6 @@ Acceptance for each fix: preserve the failure trace, identify the shared cause,
 | BUILD-03 | Open, owner inputs | Production signing/update continuity, actual Google Play key, Play app/catalog and real purchase track. Test Store is implemented; production release acceptance is not. See [[REVENUECAT-INTEGRATION]]. |
+| BUILD-04 | Reliability debug APK delivered locally | `artifacts/Ollo-0.3.2-blocking-reliability-debug-2026-10-19.apk`, SHA `31ce4da88b4e624a6286e159f39ed8fedd48413bcac3f99ca317de86a61e7829`. 91 unit tests; 43 normal/45 large-text native checks; zero lint errors; 13 package checks; 16 KB alignment. This PC's debug signer differs from earlier APKs; separate test installation required. This frozen APK has an empty RevenueCat key; SDK-enabled startup was checked separately in [[STARTUP-INVESTIGATION-2026-10-19]]. See [[BLOCKING-RELIABILITY-2026-10-19]]. |
+| BUILD-05 | 19 October accessibility debug APK | `artifacts/Ollo-0.3.2-accessibility-debug-2026-10-19.apk`, SHA `83ff217e660e772aec333f448e2af8ea9f6bc895444c06a5200d3d8518e56d89`. Countdown announcement fix; 29 scoped TalkBack checks, 91 unit tests, zero lint errors, 13 package checks and 16 KB alignment pass. Same PC debug signer as BUILD-04; earlier laptop installations cannot update in place. See [[ACCESSIBILITY-QA-2026-10-19]]. |
+| BUILD-06 | Earlier 20 October test APK | `artifacts/Ollo-0.4.0-personal-plan-debug-2026-10-20.apk`, SHA `cfc37d3923b5771b89d4012e85c69fafbd164a94e011fe59f32d3053ddca9b0c`. 133 units, 76 scoped native checks normal/200%, zero lint errors, 13 package checks and 16 KB alignment. Preserved earlier checkpoint; BUILD-07 is latest. [[PRODUCT-WORK-2026-10-20]]. |
+| BUILD-07 | Latest test APK ready, 20 October | `artifacts/Ollo-0.4.2-purpose-reminders-debug-2026-10-20.apk`, SHA `f73cd1b87c9d804aacbebcb609f9338f08c43e3aa4731a964a0b581957fe30ab`. 157 units, 150 native checks/21 normal/200% cases, zero lint errors, 13 package checks and 16 KB alignment. Verified source archive and installed hashes; same PC debug signer, uncommitted, no production publication. [[PRODUCT-WORK-2026-10-20]]. |
 | BILL-01 | Dashboard owner-deferred | Configure `lifetime` as one-time/nonconsumable, attach `ollo_pro`, current lifetime-only offering, hosted paywall branding and actual price. Do not ask for browser login again now. Current sandbox catalog price is not the proposed €15 price. |
@@ -41,7 +53,7 @@ Acceptance for each fix: preserve the failure trace, identify the shared cause,
 | BILL-03 | Future proposal | Normal blocking, essentials, emergency access and basic stats stay free. Candidate Pro extras/customization need real value and implementation before sale. ~€15 lifetime Ultimate is a hypothesis; Pro Lite needs a provider/reward/privacy/economics decision. No ad SDK or fake rewarded access. See [[LAUNCH-PRICING-AND-PRO-LITE]]. |
-| LEGAL-01 | Notice correction in progress; owner review open | Full123-coordinate scan:12embedded catalog pairs(3empty),76component names/79variants/41distinct exact notice texts. Generator/native viewer prepared; newerAPK build/native acceptance pending. Frozen4ea retained. Separate Google SDK terms/authority/applicability review stays open; no blanket legal clearance. See [[GOOGLE-SDK-TERMS-REVIEW]] and [[LAUNCH-DEPENDENCY-LICENSES]]. |
+| LEGAL-01 | Engineering acceptance passed; owner terms review open | Delivered APK `31ce4da8...`: fresh pinned-catalog check; all 42 Google notice assets plus three base license assets match source; 27 native checks pass at each normal/200% text size, including offline reading, sources, variants, rotation and Back. Scope/evidence: [[DEPENDENCY-NOTICE-ACCEPTANCE-2026-10-19]]. Separate Google SDK terms/authority/applicability review stays open; no blanket legal clearance. See [[GOOGLE-SDK-TERMS-REVIEW]]. |
 | LEGAL-02 | Owner inputs / drafts | Actual privacy identity/contact/hosting, source-current Data safety and Accessibility declarations, reviewer video and store-console submission. RevenueCat uses network services; usage/rules remain local. See [[DATA-SAFETY-WORKSHEET]] and [[ACCESSIBILITY-REVIEW-DRAFT]]. |
-| QA-STARTUP | Observed; investigation open | New API36debug/instrumented post-install startup ANR before feature results (13.741s display); a separate cold MainActivity launch completed in5.492s. Host had about1.3GiBfreeRAM. Resource/bytecode verification load observed, cause not established; reproduce outside instrumentation/on hardware before a performance claim. Evidence: project `docs/evidence/2026-10-19-opening-memory-native/confirmed/normal-startup-failed/`. |
-| QA-01 | Open | Physical Pixel/Samsung/other OEM, TalkBack, real calls/alarms, battery/reboot/overnight and update-lineage acceptance; do not substitute the API36 emulator. See project `docs/DEVICE_CHECKLIST.md`. |
-| HANDOFF-01 | In progress | Commit reviewed source/evidence and knowledge notes, verify manifests, push normal task branches if access permits; no force push or merge. Record hashes, commands, required local inputs and remaining work so PC pull is useful. APKs/local backups are not automatically included by Git. |
+| QA-STARTUP | Emulator investigation complete; historical cause open | Supplied Test Store key restored in ignored PC config. Separate diagnostic APK `dfd0d417...`: six SDK-enabled API36 startup checks pass, including ordinary/instrumented, offline/online and fresh installs; no ANR. 91 unit tests, zero lint errors, 13 package checks and 16 KB alignment pass. Original 13.741s failure lacks a main-thread stack; low-memory/original host and physical/release acceptance remain open. No speculative performance fix. See [[STARTUP-INVESTIGATION-2026-10-19]]. |
+| QA-01 | Scoped TalkBack fix verified; device acceptance open | Official API36 emulator with TalkBack 16: quiet readable countdown, normal/200% exit controls, three-question quiz and large-text landscape pass. This is selected-flow acceptance, not an app-wide accessibility audit. Physical Pixel/Samsung/other OEM, real calls/alarms, battery/reboot/overnight and update lineage remain open. See [[ACCESSIBILITY-QA-2026-10-19]] and project `docs/DEVICE_CHECKLIST.md`. |
+| HANDOFF-01 | In progress; Git changes only on request | Preserve reviewed source/evidence and knowledge notes, verify manifests and record hashes, commands, required local inputs and remaining work. Commit/push only when Daniel requests it. APKs/local backups are not automatically included by Git. |
 
@@ -52,3 +64,3 @@ Acceptance for each fix: preserve the failure trace, identify the shared cause,
 | ONBOARD-01 | Implemented and verified in scoped emulator cases | Exact-package installed suggestions, whole rows, persistent actions, English copy, optional permissions and no forced paywall. User deselections/zero optional selections survive Back/rotation/fresh activity; normal/200% font. Physical/TalkBack remain open. |
-| ONBOARD-02 | Implemented; discovery still open | Seven-step app-choice-first route plus optional nine-step history. Exact4eaAPK passed40native checks/sevenviewed captures per font, including free completion with permissions declined. Optional intention/retention experiments remain research; no telemetry. |
+| ONBOARD-02 | Personalized setup implemented; user validation open | 0.4.0 has eleven default/twelve optional-history steps with a saved personal reason, counting preference, real settings, late permissions and summary. Native normal/200% default/history completion, Settings return, decline, recreation and persistence pass. No retention lift or app-wide TalkBack claim. [[PRODUCT-WORK-2026-10-20]]. |
 | USP-01 | Research saved; experiments pending | Rank useful differentiators against current competitor overlap, not “first/only” claims. Purpose → gentle finish cue, optional remembered choices and context-aware offline alternatives are candidates. See [[LAUNCH-USP-RETENTION]] and [[FEATURE-RESEARCH]]. |
@@ -58,6 +70,7 @@ Acceptance for each fix: preserve the failure trace, identify the shared cause,
 | ADS-01 | Scripts prepared; footage pending | Preserve English Google Flow UGC concepts and real recording slots/shot list. Wait for owner footage and authorization before generating video/AI people; do not publish or spend. See [[GLOBAL-UGC-SCRIPTS]] and [[RECORDING-SHOT-LIST]]. |
-| USP-02 | Future discovery | Free-text purposes, user-chosen task-finish conditions and richer offline alternatives need discovery before implementation. Current preset/timed cue and remembered choices are built; no automatic detection of sent messages or task completion. See [[FEATURE-RESEARCH]]. |
-| DATA-01 | Future proposal | Accountless settings backup/import with validation, migration and recovery. Current CSV/JSON exports are not an import or device-restore feature. |
-| UX-02 | Future proposals | Mascot home-screen widget and optional background reminders. The Quick Settings tile already exists; no new notification permission or background reminder service was added. |
-| SCOPE-01 | Deferred roadmap | Selective Shorts/Reels and browser/website filtering need app-version/language compatibility, consent/privacy and platform-policy decisions. No selective-content blocker or VPN is active. Retain these as proposals, not launch claims. |
+| USP-02 | Implemented; scoped native acceptance passes | Written reasons/finish cues, explicit remembered defaults, check-in reschedule/dismiss/Home/Ideas, and contextual offline suggestions are in 0.4.2. Real keyboard, system panels, saved text and personal/favorite/filter ordering pass at normal/200%. Completion is self-reported. See [[PRODUCT-WORK-2026-10-20]]. |
+| DATA-01 | Implemented; scoped native acceptance passes | Strict settings backup/import has validation, preview, explicit apply, missing-app handling and installation-state preservation. Real picker preview/cancel/restore/save/re-read passes at normal/200%. Existing data exports remain a separate non-restorable format. |
+| UX-02 | Widget and optional reminders implemented | 0.4.2 retains the verified mascot widget and adds opt-in local daily reminders. Android denial/allow, private test post/Ideas action, controlled warm background delivery, pending-schedule preservation and cancellation pass at normal/200%. Timing is approximate; physical/OEM/cold-boot/battery acceptance remains open. |
+| UNLOCK-01 | Active 20 October scope; unimplemented | Unlock selected apps by a chosen exercise/task, such as push-ups. Completion mechanism, accessible alternatives, essentials/emergency access and earned-access duration are required. See [[PRODUCT-WORK-2026-10-20]]. |
+| SCOPE-01 | Active 20 October scope; unimplemented | Selective Shorts/Reels and browser/website filtering require actual enforcement, tested app/browser/language scope and clear consent/privacy. No selective-content blocker or VPN is active. Research is saved; implementation remains open. |
 
diff --git a/Kennis/company/ollo/DATA-SAFETY-WORKSHEET.md b/Kennis/company/ollo/DATA-SAFETY-WORKSHEET.md
index 252f594..3e6a8da 100644
--- a/Kennis/company/ollo/DATA-SAFETY-WORKSHEET.md
+++ b/Kennis/company/ollo/DATA-SAFETY-WORKSHEET.md
@@ -3,3 +3,3 @@
 **Status:** working evidence worksheet; not a Play Console submission, legal certification, or final policy decision.  
-**Latest source review:**18October2026,0.3.0preview. RevenueCat10.28.1 core/UI is now integrated; the earlier offline/no-SDK answers below are historical and must not be filed for this candidate.
+**Latest source review:**20October2026,0.5.0 local source delta. RevenueCat10.28.1 core/UI remains integrated; the earlier offline/no-SDK answers below are historical and must not be filed for this candidate. The 0.5.0 APK has not been accepted.
 
@@ -7,2 +7,14 @@
 
+### 20 October local-feature delta
+
+- The 0.5.0 source delta adds up to 30 custom quiz cards (question, answer and two alternatives), a self-described exercise task (up to 120 characters), an optional proximity repetition counter, earned-minute settings, palette/opening greeting (greeting up to 80 characters), and content-filter preferences with up to 100 blocked domains. These settings are local configuration. Raw JSON export contains configuration including the filter-consent state; it is not a restorable settings backup.
+- The user starts the proximity counter while in the resumed protection host. Ollo counts complete far-near-far cycles from the proximity sensor; it does not verify form or whether an exercise occurred. Users can instead report completion of their own task. Counts and earned access are volatile, use a monotonic fixed window, are limited to the same boot, and are lost on process restart. They are not backed up. No camera/microphone or body-sensor permission and no new SDK are added for this feature.
+- Accessibility node retrieval is a separate, opt-in capability: only after separate Content filter consent and an enabled target filter, for target YouTube/Chrome windows, visible non-password nodes only, bounded to 512 nodes and depth 32. Only the visible Chrome URL bar and YouTube tab label text are read. Node attributes are transient, processed locally, and not stored or transmitted. Runtime events and `FLAG_REPORT_VIEW_IDS` are enabled only for opt-in filtering. Turning off consent clears filters.
+- Observed YouTube matching is limited to the selected English Shorts tab in YouTube 19.17.42. Native Instagram is unsupported; Chrome Reels matching is limited to visible `/reel` and `/reels` paths. Chrome website rules use the visible, unfocused address field and do not block network traffic. Chrome-route and actual blocking behavior remain unverified; the AVD tree observation alone is not evidence of successful blocking.
+- Settings backup is a strict schema-4 format importing schemas 1 through 4. It includes the new user configuration and optional filter preferences, but excludes installation-only Content filter consent (the current install's consent is preserved on restore), purchases, OS permissions, usage, timers, and volatile exercise state. The user previews/applies it; a chosen cloud document provider remains outside Ollo's storage control.
+- Android activity/screen lifecycle events supplement summary buckets to estimate calendar-day usage; event data remains local. No new SDK, advertising identifier access, camera/microphone/body-sensor permission or Ollo server is introduced by these features. The app's existing RevenueCat network processing and permissions remain as described below.
+- These are source/runtime facts for the testing preview, not completed Play Console answers. The 0.5.0 APK has not been accepted; no runtime claim is made for content-filter blocking. Exact candidate and test scopes are in [[PRODUCT-WORK-2026-10-20]]. The earlier no-SDK/no-restore statements below must not be submitted as current facts.
+
+### Purchase services
+
 - RevenueCat adds purchase-history processing off-device. A blanket no-data-collected answer is no longer supportable. Its [official Google Play guidance](https://www.revenuecat.com/docs/platform-resources/google-platform-resources/google-plays-data-safety) calls for purchase history, non-ephemeral processing and purchase-service purposes including analytics; review the live form and actual integrations before submission.
@@ -28,4 +40,4 @@ RevenueCat core10.28.1 declares BillingClient8.3.0, whose primary POM declares G
 | Android usage history | With the user-granted Usage access, reads `UsageStatsManager` daily buckets (package name, first/last time, foreground total). Reads up to 30 previous days for displayed history and separately imports a baseline. | Android owns its historical UsageStats. Ollo’s imported baseline is saved in the local Room snapshot; this app does not clear Android’s OS-owned history. | `UsageReader.queryDaily`, `UsageHistoryReader`; `AppController.readUsage` and `importBaseline`. |
-| Foreground/window changes | Accessibility service receives only `TYPE_WINDOW_STATE_CHANGED`; reads the event package name and checks class name only to filter most Ollo overlay events, filters keyboard packages, and passes the package name to the controller. It does not retrieve window text or content (`canRetrieveWindowContent=false`, `isAccessibilityTool=false`). | Ollo stores measured foreground intervals for eligible packages in Room as package name, start/end wall times, duration and timezone. `dao.trim` removes intervals older than 32 days when Ollo processes a new day. If Ollo is not running, cleanup waits for that later processing; this is not an always-running 32-day deletion job. | `res/xml/accessibility_service.xml`; `OlloAccessibilityService.onAccessibilityEvent`; `AppController.account` and `finalizeDay`; `UsageIntervalEntity`. |
-| Rules and history | Stores selected package policies, schedules, goals, local timer/routine state, baseline, and frozen day outcomes in a Room JSON snapshot. | Frozen day outcomes and morning occurrences are capped at the latest 370 records each; this is a record cap, not a promise of exactly 370 calendar days. | `OlloDatabase.StateStore`; `Models.StoredState`; `RuleEngine` morning occurrence retention; `AppController.finalizeDay`. |
+| Foreground/window changes and optional content filtering | The always-configured use flow processes window-change package identifiers for rules and usage intervals. Content-node retrieval is separately gated on explicit Content filter consent plus an enabled filter; retrieval is limited to target YouTube/Chrome, visible non-password nodes, a 512-node/32-depth bound, and selected URL-bar/tab-label text. Node attributes are transient and not stored or transmitted. Runtime node events and view IDs are opt-in. | Existing eligible foreground intervals remain in local Room as package name, start/end wall times, duration and timezone, trimmed after 32 days when a new day is processed. Filter choices/domains are local configuration; disabling consent clears them. The consent is installation-only. | `res/xml/accessibility_service.xml`; `OlloAccessibilityService`; `ContentFilters`; `ContentFilterScreen`; `Models.Config`. |
+| Rules, activity content, exercise unlock and history | Room JSON state stores quiz cards (question, answer, two alternatives; max 30), an exercise-task description (max 120 chars), earned-minute settings, palette, opening greeting (max 80 chars), optional filter toggles/domains (max 100), and other rules/preferences. Proximity counting starts only when the user starts it in the resumed protection host; full far-near-far cycles count as repetitions, without form/exercise verification. A user-reported task completion remains available. | Sensor counts and earned access are volatile, monotonic-window state and lost on process restart; never in backup. Other stored settings are local configuration. Frozen day outcomes and morning occurrences are capped at the latest 370 records each. | `Models.Config`, `StoredState`; `ExerciseUnlock`; `ContentFilters`; `AppController`; `OlloDatabase.StateStore`; `RuleEngine`; `AppController.finalizeDay`. |
 | User-requested CSV export | User launches Android `CreateDocument` and selects a destination. Ollo writes a CSV with `day,package,foreground_ms,source,classification_version` from displayed history plus today. | Destination is the URI returned by the document provider; it may be local or a cloud-backed provider chosen by the user. Ollo does not choose the provider or inspect its downstream handling. | `OlloApp.SettingsScreen`; `AppController.exportCsv`. |
@@ -33,4 +45,4 @@ RevenueCat core10.28.1 declares BillingClient8.3.0, whose primary POM declares G
 | User-triggered measurement deletion | Settings confirmation calls `clearMeasurement`: deletes Ollo’s detailed interval rows, clears imported baseline and frozen outcomes, resets local counters/reliability fields, then rereads UsageStats for fresh local display. | Retains rules/configuration and morning-start operational records; it does not erase Android’s OS-owned UsageStats, prior saved exports, or data outside Ollo’s private storage. Explain this limit in the deletion flow/policy. | `OlloApp.SettingsScreen`; `AppController.clearMeasurement`; `OlloDao.clearUsage`. |
-| Backup and device transfer | Manifest sets `allowBackup=false`. Legacy full-backup rules exclude all listed app domains; Android 12+ extraction rules exclude the same domains under both cloud backup and device transfer. | Source config excludes app files, database, shared preferences, root and external domains. Confirm the packaged release manifest/resources and supported-device behavior at release time. | `AndroidManifest.xml`; `res/xml/backup_rules.xml`; `res/xml/data_extraction_rules.xml`. |
-| Network / SDK | Manifest has no `INTERNET` permission; reviewed Gradle dependencies contain no analytics, crash-reporting, billing, or account SDK. | No app server or app account flow exists in reviewed source. This does not settle the user-selected document-provider export question or Play’s other form questions. | `AndroidManifest.xml`; `app/build.gradle.kts`; README product description. |
+| Manual settings backup / data export | Strict settings schema 4 imports schema versions 1–4. Backup contains supported config including quiz cards, exercise task settings, appearance and filter settings, but excludes installation-only Content filter consent, purchases, OS permissions, usage, timers and volatile exercise state. Restore preserves the install's current filter consent. Separate JSON data export includes Config, including content-filter consent state and blocked domains, and cannot be restored as a settings backup. | User previews/applies backup and chooses a document-provider destination. Export files may be local or cloud-backed. | `SettingsBackup`; `SettingsBackupScreen`; `AppController.exportSettings`; `Models.Config`. |
+| Network / SDK / feature permissions | Existing RevenueCat-related manifest permissions and SDK remain. The 0.5.0 feature delta adds no SDK or network service, camera/microphone permission, or body-sensor permission. Content filtering reads selected on-device accessibility nodes only after separate consent and enabled filter choice; it does not block network traffic. | The absence of Ollo transmission for these local features does not change RevenueCat processing or settle user-selected cloud-provider exports. | `AndroidManifest.xml`; `app/build.gradle.kts`; current feature/source review. |
 
@@ -40,7 +52,7 @@ RevenueCat core10.28.1 declares BillingClient8.3.0, whose primary POM declares G
 |---|---|---|
-| Does the app collect data? | **No collection is implemented by an Ollo server or SDK.** For a local document-provider destination, Play’s on-device-only rule says the exported data is not collected. A cloud-backed provider may transmit the Ollo-generated file off-device; because Ollo exposes that route, do not submit a blanket “no data collected” answer until the owner has checked whether that provider handoff constitutes transmitting data from the app under Play’s definition. If it does, declare the affected data types as optional (the user chooses whether to export) and App functionality as the purpose. | The developer-facing guide defines collection as transmitting data from the app off-device and excludes data processed only locally. The user-initiated transfer exception appears under sharing; it does not itself exempt a transmission from collection. Ollo writes through the URI returned by `CreateDocument` and cannot determine from source whether a selected provider stores locally or uploads. No app server, Internet permission, or SDK is present, but those facts alone do not resolve a provider-mediated export. |
+| Does the app collect data? | RevenueCat purchase processing remains the current off-device SDK collection described above. Ollo's accessibility-node, proximity-counter, config, usage-history and filter-rule flows are locally processed; no Ollo-controlled service or SDK transmission of these feature data is implemented. For a local document-provider destination, Play’s on-device-only rule says the exported data is not collected. A cloud-backed provider may transmit an Ollo-generated file off-device; do not submit a blanket answer until the owner checks whether that provider handoff is transmission by the app under Play’s definition. If it is, declare the affected export data types as optional for App functionality. | The developer-facing guide defines collection as transmitting data from the app off-device and excludes data processed only locally. User-initiated transfer is a separate sharing exception and does not itself resolve collection. Ollo writes through the URI returned by `CreateDocument`, so it cannot determine from source whether a chosen provider stores locally or uploads. Existing RevenueCat transmission is described above; no Ollo server sends local feature data. |
 | Does the app share data? | **The explicit user-triggered export likely falls under Play’s exception for a specific user-initiated transfer the user reasonably expects**, including when a provider is another app; no “shared” declaration is likely needed for that export under this exception. | The developer guide includes on-device transfer to another app in the general sharing definition; the consumer-facing guidance says some specific user-initiated transfers where the user reasonably expects data to be shared need not be declared as shared. Ollo’s user invokes Export and chooses the destination. Make that destination choice clear in-product. This exception does not settle collection for an off-device provider upload, nor does it cover future analytics or billing SDKs. |
 | Potential data types if Play says reportable | Review **Installed apps** (package inventory/selected packages and usage attached to package names) and any appropriate usage category in the current Play taxonomy. Do not classify routine Ollo page taps as measured app usage. | Play’s taxonomy defines “Installed apps” as information about apps installed on the device; its “App interactions” example is interaction with the app. Ask the Play Console reviewer/policy contact to resolve the best category for foreground package/time data and user-exported records. No claim that Ollo sends these data to a developer server. |
-| Purposes, if any data type is declared | App functionality for locally applying user-selected rules and showing usage history; export is user-directed file creation. | No advertising, analytics, personalization service, or developer communications are implemented. Re-evaluate if SDKs or network functionality are added. |
-| Is collection optional? | Do not answer until deciding whether any export is “collection” in the current form. Usage access and Accessibility are optional capabilities explicitly enabled by the user; core protections are incomplete without the relevant settings. | Permission/capability access is not by itself the Data safety collection answer. The app’s in-product disclosure explains package/window metadata and that screen contents are not retrieved. Verify the live disclosure and consent gates in the release. |
+| Purposes, if any data type is declared | App functionality for user-selected rules, local usage history, content filtering, opening quiz/activity features, exercise-unlock options and user-directed export. RevenueCat purposes remain separately described above. | The new local features do not add an analytics/personalization service or developer communication. Re-evaluate if SDKs or network functionality change. |
+| Is collection optional? | Do not answer until deciding whether any export is “collection” in the current form. Usage Access, Accessibility, Content filter consent and feature choices are user-enabled; relevant features do not operate without their required access/consent. | Capability access is not itself the Data safety collection answer. The in-product disclosure must explain targeted visible node retrieval, local/transient processing and filter scope. Verify the live disclosure and separate consent gates in the exact release. |
 | Is data encrypted in transit? | Do not claim a blanket in-transit encryption answer for the export feature. | Ollo does not send app data to its own server. A selected document provider controls the route and its transport/security. The Play help page cautions that destinations chosen for user-directed transfer may have different security practices. No server transport is implemented to assess. |
@@ -48,3 +60,3 @@ RevenueCat core10.28.1 declares BillingClient8.3.0, whose primary POM declares G
 | App account deletion | **No Ollo account is created, authenticated, or managed in the reviewed product.** The Play developer/store account is not an Ollo user account. | The Play account-deletion requirement is triggered by in-app or app-directed account creation. If account creation, sign-in, or a service identity is introduced, add discoverable in-app deletion and a public web deletion request path, and delete associated service-provider data as required. Confirm the live form’s general data-deletion questions separately; their presence does not mean an Ollo user account exists. |
-| Backup / restore | App data is configured to be excluded from cloud backup and Android device transfer. | The 17 October packaged review guard resolves the actual manifest references and verifies the five current storage domains are excluded at `.` in legacy, cloud and device-transfer rules. A signed fixture missing device-transfer rules fails that guard. Supported OS/OEM behavior and future device-protected storage use remain separate acceptance; this is not a device-matrix validation result. |
+| Backup / restore | App data is configured to be excluded from OS cloud backup and Android device transfer. Manual schema-4 settings backup strictly imports schemas 1–4 and excludes Content filter consent, purchases, OS permissions, usage, timers and volatile exercise state. Raw JSON data export is different and includes configuration/consent. | The prior 17 October packaged review guard applies only to the earlier candidate. Confirm packaged backup rules and schema-4 behavior on the exact release. Supported OS/OEM behavior remains separate acceptance; no 0.5.0 APK is accepted. |
 
diff --git a/Kennis/company/ollo/ENGLISH-PRIVACY-POLICY-DRAFT.md b/Kennis/company/ollo/ENGLISH-PRIVACY-POLICY-DRAFT.md
index 63cb9b3..9c30913 100644
--- a/Kennis/company/ollo/ENGLISH-PRIVACY-POLICY-DRAFT.md
+++ b/Kennis/company/ollo/ENGLISH-PRIVACY-POLICY-DRAFT.md
@@ -3,3 +3,3 @@ title: Ollo English privacy policy draft
 created: 2026-10-18
-updated: 2026-10-18
+updated: 2026-10-20
 type: project
@@ -24,9 +24,13 @@ To let you select apps, Ollo reads the names and package identifiers of apps ava
 
-If you enable Android Usage Access, Ollo can read Android's available daily usage summaries, including app package names and foreground-use totals. Ollo can display up to 30 previous days of available Android usage history. You can also choose to import the preceding seven days as a starting baseline. Android maintains its own usage history; Ollo cannot delete it.
+If you enable Android Usage Access, Ollo can read Android's available usage summaries and app/screen lifecycle events, including app package names and foreground-use information. It uses events to estimate calendar-day use when Android's summary interval does not match the requested day. Figures and coverage depend on what Android provides; exact agreement with Digital Wellbeing is not promised. Ollo can display up to 30 previous days of available Android usage history. You can also choose to import the preceding seven days as a starting baseline. Android maintains its own usage history; Ollo cannot delete it.
 
-If you enable Ollo's Accessibility service, Android sends Ollo app/window-change events. Ollo uses the foreground app's package identifier to apply your rules and measure app use. This includes foreground-use intervals for apps beyond only the apps you selected as distractions. Ollo saves eligible intervals locally with the package name, start and end times, duration, and time zone. The service does not retrieve screen contents. Ollo does not read or store message contents, typed text, or screenshots.
+If you enable Ollo's Accessibility service, Android sends Ollo app/window-change events. Ollo uses the foreground app's package identifier to apply your rules and measure app use. This includes foreground-use intervals for apps beyond only the apps you selected as distractions. Ollo saves eligible intervals locally with the package name, start and end times, duration, and time zone. If you separately consent to Content filters and enable a supported filter, Ollo can also retrieve a bounded set of visible accessibility nodes for the targeted app, only while that filter is enabled. The current source limits this to the selected YouTube Shorts tab and Chrome's visible address field; it excludes password fields and reads the Chrome address only when it is not being edited. Retrieved node attributes are evaluated temporarily on your device and are not stored or transmitted by Ollo. This does not include screenshots or general page or message reading. The YouTube tab match was observed in version 19.17.42 in English; actual blocking remains unverified. Native Instagram screens are not supported; Instagram Reels matching is limited to visible `/reel` and `/reels` paths in Chrome. Website matching checks the visible address locally and does not block network traffic. You can turn off consent, which clears the filter settings.
 
-Ollo also stores your settings and app rules, schedules, goals, routine records, quiz preferences, favorites, an optional imported baseline, and daily results in private app storage. These records are used to run the features you configure and show your overview.
+Ollo also stores your settings and app rules, schedules, goals, routine records, quiz preferences and up to 30 custom quiz cards (questions, answers and two alternatives), favorites, an optional imported baseline, and daily results in private app storage. You can save a self-described exercise task (up to 120 characters), a repetition target and earned-minute setting, a theme choice, and an opening greeting (up to 80 characters). Content-filter settings can include enabled filter choices, blocked domains, and your installation's separate filter-consent state. These records are used to run the features you configure and show your overview.
 
-When you choose an opening plan, Ollo temporarily processes the selected app, the purpose you chose, and a 5-, 10-, or 20-minute period on your device. The current plan is held in memory for that opening flow. It is not written to Ollo's stored app data and is not included in CSV or JSON exports.
+When you choose an opening plan, Ollo processes the selected app, a preset or written purpose, an optional written finish condition, and a 5-, 10-, or 20-minute check-in period on your device. The active plan is held in memory. If you select "Remember for this app", Ollo saves your purpose, finish condition and time as defaults in private app storage; these saved choices are included in settings JSON exports and settings backups. You still confirm each opening and can forget a saved choice in the opening form. Ollo does not determine whether your message or task is completed.
+
+Your optional personal activity and favorites help order offline suggestions. The home-screen widget can show your saved personal activity. Optional daily reminders use local scheduling state and Android notifications after you enable them. Your personal activity may appear in a notification; Android controls lock-screen visibility. You can turn reminders off in Ollo or block notifications in Android. Reminder delivery can be delayed by Android and battery settings.
+
+If you choose to use the exercise unlock, you start the repetition counter yourself while Ollo's protection screen is active. Ollo can use the device's proximity sensor to count full far-near-far cycles; this does not verify exercise, form, or that a push-up occurred. An accessible alternative lets you report completion of your own task. The counter and any short earned access period are held only in memory, use a monotonic time window, and are lost if the process or device restarts; they are not included in settings backups. These features add no camera or microphone access, body-sensor permission, or SDK.
 
@@ -40,3 +44,3 @@ You can turn off Usage Access or Accessibility access in Android settings; doing
 
-Ollo is configured to exclude its app data from Android cloud backup and device transfer. A JSON export is not a full app backup, and Ollo has no general settings restore/import feature. The optional baseline import reads available Android usage data; it does not restore app settings.
+Ollo is configured to exclude its app data from Android cloud backup and device transfer. The separate settings-backup feature lets you save and restore your rules and preferences after reviewing a preview. The current strict schema-4 importer accepts schemas 1 through 4. Settings backups exclude measurements, exercise counter/grant state, Android permissions, Accessibility and Content filter consent, and purchases. Restoring a backup does not copy Content filter consent; the consent already set on the installation is preserved. A data export is a different format and cannot be restored as a settings backup. The user-requested JSON data export includes configuration, including blocked-domain rules and the Content filter consent state. The optional baseline import reads available Android usage data; it does not restore app settings.
 
@@ -44,3 +48,3 @@ Ollo is configured to exclude its app data from Android cloud backup and device
 
-Export is a manual action. CSV contains daily app-use totals with package identifiers, dates, source/coverage labels, and a classification version. JSON contains configuration, an optional baseline, and daily results. You choose where Android saves the file. The chosen document provider may be local or cloud-backed; that provider controls its own security, storage, syncing, sharing, and deletion. Ollo cannot remove a file after it has been saved there. Ollo does not otherwise send these records to an Ollo server.
+Export is a manual action. CSV contains daily app-use totals with package identifiers, dates, source/coverage labels, and a classification version. JSON contains configuration, an optional baseline, and daily results; configuration includes custom quiz cards, self-described exercise task, content-filter preferences, blocked domains and consent state. You choose where Android saves the file. The chosen document provider may be local or cloud-backed; that provider controls its own security, storage, syncing, sharing, and deletion. Ollo cannot remove a file after it has been saved there. Ollo does not otherwise send these records or retrieved accessibility node attributes to an Ollo server.
 
@@ -58,2 +62,4 @@ Usage Access and Accessibility access are optional Android settings that you ena
 
+Daily reminders are off by default. On Android versions that require notification permission, Ollo requests it when you choose to enable reminders. Declining keeps reminders off and leaves a route to Android notification settings.
+
 ## Internal preparation — not part of proposed public copy
@@ -68,4 +74,4 @@ Usage Access and Accessibility access are optional Android settings that you ena
 | Intended countries/jurisdictions and audience/age declaration | Unknown; no legal basis, age limit, or compliance conclusion is supplied. |
-| Interface language shown in the current source build | English-first UI approved and implemented. Earlier native verification applies to the0.2.0English candidate; new0.3.0onboarding/paywall runtime acceptance remains pending. |
-| Exact release/minified artifact and any changed dependencies or permissions | Source `b64c189`; minified releasef26ecf… passed34scoped native checks with a real five-minute cue. This is not a whole-package privacy certification; future changes must be rechecked. |
+| Interface language shown in the current source build | English-first UI is present. The YouTube Shorts tab observation was for YouTube 19.17.42 in English. Actual content-filter blocking and the current 0.5.0 release runtime are not accepted or verified. |
+| Exact release/minified artifact and any changed dependencies or permissions | The 0.5.0 source delta is not an accepted APK. Prior minified artifact checks apply only to their earlier candidate and do not verify these new features. Recheck the exact signed package, merged manifest, dependencies, backup rules and runtime behavior before release. |
 
@@ -73,2 +79,4 @@ Usage Access and Accessibility access are optional Android settings that you ena
 
+20 October source update: the 0.5.0 local source delta adds custom quiz cards, a self-described exercise task and proximity-based repetition counter, appearance/greeting settings, opt-in content-filter preferences, and schema-4 settings backups (strict imports for schemas 1–4). Content-filter node retrieval is conditional on separate consent and enabled target filters; its bounded visible attributes are transient and local. Exercise counts are user-started sensor cycles, not exercise verification. YouTube's selected English Shorts tab was observed on version 19.17.42; actual blocking and Chrome route behavior have not been accepted or verified. No 0.5.0 APK is claimed accepted. See [[PRODUCT-WORK-2026-10-20]] for current source/artifact evidence and gaps. Final public policy still requires owner details and release review. The older source-specific evidence below remains historical.
+
 - [User data — Google Play Console Help](https://support.google.com/googleplay/android-developer/answer/10144311?hl=en-GB), accessed **18 October 2026**. The official page says a policy must describe data access/use/sharing, identify the app or developer, provide a privacy point of contact, state retention/deletion, and be linked in Play Console, with a policy link or full text inside the app; the public URL must be active, accessible and non-PDF. This is preparation guidance, not legal approval.
@@ -80,3 +88,3 @@ Historical offline evidence at commit `b64c189` (network/SDK statements in this
 - [`PlatformAccess.kt`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/java/app/ollo/platform/PlatformAccess.kt): launcher-visible app selection and package labels.
-- [`OlloAccessibilityService.kt`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/java/app/ollo/platform/OlloAccessibilityService.kt) and [`accessibility_service.xml`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/res/xml/accessibility_service.xml): `TYPE_WINDOW_STATE_CHANGED`, package-based handling, and `canRetrieveWindowContent=false`.
+- [`OlloAccessibilityService.kt`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/java/app/ollo/platform/OlloAccessibilityService.kt) and [`accessibility_service.xml`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/res/xml/accessibility_service.xml): historical `b64c189` behavior had `canRetrieveWindowContent=false`; this is superseded by 0.5.0 source. Current content retrieval is conditional on separate filter consent and enabled target filters, bounded to 512 nodes/depth 32, and limited to visible non-password UI in YouTube/Chrome. `REPORT_VIEW_IDS` and runtime node events are opt-in. Runtime blocking remains unverified.
 - [`AppController.kt`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/java/app/ollo/data/AppController.kt), [`UsageReader.kt`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/java/app/ollo/data/UsageReader.kt), [`OlloDatabase.kt`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/java/app/ollo/data/OlloDatabase.kt), and [`Models.kt`](C:/Users/Daniël/Desktop/Codex/projecten/Ollo/app/src/main/java/app/ollo/domain/Models.kt): locally recorded intervals, Android usage summaries, 32-day trim trigger, record caps, deletion scope, and CSV/JSON contents.
@@ -87,3 +95,3 @@ Historical offline evidence at commit `b64c189` (network/SDK statements in this
 
-The Accessibility disclosure in the app is separate from this policy. The current implementation presents an in-app disclosure and affirmative acceptance before launching Accessibility settings, but this draft does not certify Play-policy compliance. Storage/backup wording describes the current configuration; OEM behavior and the final signed package are not verified here. Actual local CSV/JSON writes were checked in [[FACTS-EXPORT-IMPLEMENTATION]]; cloud-provider sync, sharing and deletion remain untested.
+The Accessibility service disclosure and Content filter consent are separate from this policy. Content-filter consent is required before node retrieval and enabled filters; turning it off clears filter settings. This draft does not certify Play-policy compliance. Storage/backup wording describes the 0.5.0 source configuration; OEM behavior, content-filter runtime behavior and the final signed package are not verified here. Actual local CSV/JSON writes were checked in [[FACTS-EXPORT-IMPLEMENTATION]]; cloud-provider sync, sharing and deletion remain untested.
 
diff --git a/Kennis/company/ollo/FEATURE-RESEARCH.md b/Kennis/company/ollo/FEATURE-RESEARCH.md
index 2470157..78c76fc 100644
--- a/Kennis/company/ollo/FEATURE-RESEARCH.md
+++ b/Kennis/company/ollo/FEATURE-RESEARCH.md
@@ -65,2 +65,6 @@ Ranking weighs potential user value, fit with Ollo’s current architecture and
 
+## Owner feature idea - 19 October 2026
+
+**Exercise and task-based unlocking:** Daniel suggested unlocking selected apps after doing push-ups or completing another chosen task. Keep this as a future feature idea, tracked as `UNLOCK-01` in [[BACKLOG]]. Before building, choose how completion is confirmed, accessible alternatives, how long access lasts, and how essentials/emergency access works. No exercise detection, sensor/camera permission or task-verification feature was added. This owner suggestion does not change the research ranking or establish demand or efficacy.
+
 ## Android quiz overlap check — 17 October 2026
diff --git a/Kennis/company/ollo/GOOGLE-SDK-TERMS-REVIEW.md b/Kennis/company/ollo/GOOGLE-SDK-TERMS-REVIEW.md
index a859399..844455a 100644
--- a/Kennis/company/ollo/GOOGLE-SDK-TERMS-REVIEW.md
+++ b/Kennis/company/ollo/GOOGLE-SDK-TERMS-REVIEW.md
@@ -56 +56,7 @@ The existing Apache2.0, RevenueCat MIT and CommonMark BSD-2 text and attribution
 Native reader acceptance is still pending at this checkpoint: two attempts were covered by an Android System UI ANR dialog before the first page assertion; each has0accepted phases and its own diagnostic capture, followed by original APK/private-file/settings restoration and owned-VM stop. A normal MainActivity-route attempt is in progress. No app fix or performance fix is inferred from changing the test entry. The frozen4ea APK remains available. Separate SDK agreement authority/applicability and public-release acceptance are not closed by this notice-preservation work.
+
+## Technical acceptance follow-up - 19 October
+
+The pending-native status above is superseded by successful reader verification. Earlier recovery evidence at source `2a10ebd519a8ace71c9b568db2812f591db90ab5` records 23 checks per text size on APK `4dcb54fe3b237c09bee5dc5161552d8a81beaae760867e645b29ea3592d482c3`. The current delivered APK `31ce4da88b4e624a6286e159f39ed8fedd48413bcac3f99ca317de86a61e7829` was checked again on the dedicated official API 36 emulator: 27 native checks pass at both normal and 200% text size, offline, with sources, terminal paragraph, variants, rotation and Back navigation. All 42 Google notice assets plus the three base license assets match source bytes, and a fresh generator `--check` passes.
+
+[[DEPENDENCY-NOTICE-ACCEPTANCE-2026-10-19]] records the exact artifact, evidence, sampled UI scope and remaining acceptance. This closes the reader's engineering verification gap. It does not resolve the SDK agreement authority/applicability questions above, establish production/minified acceptance, or diagnose the historical startup ANR.
diff --git a/Kennis/company/ollo/PRODUCTION-READINESS.md b/Kennis/company/ollo/PRODUCTION-READINESS.md
index 4eb33ee..83156d9 100644
--- a/Kennis/company/ollo/PRODUCTION-READINESS.md
+++ b/Kennis/company/ollo/PRODUCTION-READINESS.md
@@ -2,2 +2,4 @@
 
+**20 October update:** Current autonomous work and the latest 0.4.2 test-candidate evidence are in [[PRODUCT-WORK-2026-10-20]]: 157 unit tests, 150 selected native checks, 13 package checks and 16 KB alignment pass. The older version/source acceptance below is historical. Production signing, live billing, owner declarations and physical-device/store acceptance remain open; a debug APK does not close those gates.
+
 **Status date: 19 October 2026.** Current source checkpoint `6f798f9` builds versionCode 5 / versionName `0.3.1-preview`. This candidate passed91unit tests,lint0errors/18existing warnings and13debug-package checks. Remembered-choice native checks passed44/fourviewed captures at each normal/200%font; onboarding normal40checks passed,200%phase is finishing. A label-only optional-essentials clarification is pending rebuild/confirmation. Its default path is a seven-step, app-choice-first setup; the optional usage-history path retains nine steps. Do not treat source presence as candidate acceptance.
diff --git a/Kennis/company/ollo/README.md b/Kennis/company/ollo/README.md
index f389750..7401ec4 100644
--- a/Kennis/company/ollo/README.md
+++ b/Kennis/company/ollo/README.md
@@ -3,3 +3,3 @@ title: Ollo working index
 created: 2026-10-16
-updated: 2026-10-19
+updated: 2026-10-20
 type: project
@@ -14,6 +14,11 @@ Ollo is currently a native Android review app: usage/rules stay local, while the
 
+**Latest test APK, 20 October:** [Ollo 0.4.2 purposes and reminders](E:/MData/projecten/Ollo/artifacts/Ollo-0.4.2-purpose-reminders-debug-2026-10-20.apk). SHA-256 `f73cd1b87c9d804aacbebcb609f9338f08c43e3aa4731a964a0b581957fe30ab`; 157 unit tests, 150 native checks in 21 normal/200% cases, 13 package checks and 16 KB alignment pass; zero lint errors. Includes custom reasons/finish cues, better check-in returns, contextual offline suggestions and optional local reminders alongside the 0.4.0 features. Source and installed hashes match the preserved archive. See [[PRODUCT-WORK-2026-10-20]] for exact evidence, failed attempts, limits and cleanup. Five requested feature groups and production gates stay open; source is uncommitted.
+
 | Start here | What it answers |
 |---|---|
+| [[PRODUCT-WORK-2026-10-20]] | Current full autonomous objective, 22:00 APK target, five-hour reserve, implementation and exact acceptance status |
+| [[USP-ONBOARDING-RESEARCH-2026-10-20]] | Current primary-source overlap check and parent purpose/finish, personalization and Pro decisions |
+| [[ANDROID-USAGE-PERMISSIONS-2026-10-20]] | Android totals/events, permission routes, exercise input and browser/filtering constraints |
 | [[OLLO-WRAP-UP-2026-10-17]] | Updated16–19October founder summary: app improvements, research, English scripts, assets and remaining decisions |
-| [[BACKLOG]] | Single unfinished-work list, reported bugs, deferred SDKs and07:00 overnight deadline |
+| [[BACKLOG]] | Current unfinished-work list, reported bugs, owner launch actions and historical milestones |
 | [[CONTINUOUS-IMPROVEMENT]] | Latest testedAPK/Git handoff, safe runtime cleanup, reset reserve and19October07:00hard stop; older entries historical |
@@ -69,3 +74,3 @@ Ollo is currently a native Android review app: usage/rules stay local, while the
 
-**Latest human direction,18–19October:** bounded overnight launch preparation; hard stop19October07:00Europe/Amsterdam. First natural window uses10%closing/5%reserve; final window closes25%/stops substantive work20%remaining. Delete the heartbeat at the deadline. The source repo contains `docs/OVERNIGHT_HANDOFF.md`; unfinished work lives in [[BACKLOG]]. All current features remain free during testing; show a non-gating Pro preview and research special future extras/customization. Gradle builds and Android Studio emulation; the old review VM stays stopped/restoration deferred.
+**Latest human direction,20 October:** work autonomously on the full product list using scoped Luna help and parent engineering/product decisions. Deliver a testable APK by approximately 22:00 Amsterdam, retaining at least 20% of the five-hour allowance for build, checks and handoff. Use Gradle and the official Android Studio emulator. All current features remain free during testing. No commits or pushes unless requested; preserve installation data. The earlier overnight deadline is historical. [[PRODUCT-WORK-2026-10-20]] holds the current checklist and candidate evidence.
 
@@ -77,3 +82,3 @@ Ollo is currently a native Android review app: usage/rules stay local, while the
 
-The bounded overnight loop is active until19October07:00Amsterdam. Follow the live checkpoint and latest two-window/final20%reserve override; earlier unlimited-loop/5%rules do not extend this deadline. Physical-device/OEM acceptance and evidence of paid demand still require real external inputs. They are remaining limitations, not instructions to start another task.
+Follow the active 20 October work plan: finish trustworthy setup/figures and reproduced bug fixes, validate settings portability/widget, then continue the remaining purpose/finish, exercise/task, alternatives/learning, reminder/filter and customization requests. Keep the full objective active across APK checkpoints. Physical-device/OEM acceptance and evidence of paid demand remain separate from emulator/build evidence.
 
```

## `6626780` — chore: register Learnins and Ollo submodules

Path counts: M=1

```text
M	.gitmodules
```

Text-file diffs:

```diff
diff --git a/.gitmodules b/.gitmodules
index eca7021..b91fb01 100644
--- a/.gitmodules
+++ b/.gitmodules
@@ -59,2 +59,12 @@
 
+[submodule "projecten/Learnins"]
+	path = projecten/Learnins
+	url = https://github.com/geinigegastcoding/Learnins.git
+	branch = main
+
+[submodule "projecten/Ollo"]
+	path = projecten/Ollo
+	url = https://github.com/geinigegastcoding/Ollo.git
+	branch = main
+
 [submodule "projecten/fitness-app"]
```

## `36fe17f` — chore: hand off workspace state

Path counts: A=35, M=2

```text
M	AGENTS.md
M	projecten/N-Lang
A	projecten/melo-android/.gitignore
A	projecten/melo-android/app/build.gradle.kts
A	projecten/melo-android/app/proguard-rules.pro
A	projecten/melo-android/app/src/main/AndroidManifest.xml
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/MainActivity.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/data/SoundRepository.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/data/SpotifyExporter.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/data/TikTokDownloader.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/model/Models.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/player/MeloPlayer.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/player/PlaybackService.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/components/AsyncImage.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/components/MeloCommon.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/screens/AddSoundScreen.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/screens/HomeScreen.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/screens/ImportDialog.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/screens/PlayerSheet.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/screens/PlaylistDetailScreen.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/screens/SettingsScreen.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/screens/TrimDialog.kt
A	projecten/melo-android/app/src/main/java/com/melo/musicapp/ui/theme/Theme.kt
A	projecten/melo-android/app/src/main/res/drawable/ic_melo_logo.xml
A	projecten/melo-android/app/src/main/res/drawable/ic_melo_notification.xml
A	projecten/melo-android/app/src/main/res/values/colors.xml
A	projecten/melo-android/app/src/main/res/values/strings.xml
A	projecten/melo-android/app/src/main/res/values/themes.xml
A	projecten/melo-android/build.gradle.kts
A	projecten/melo-android/gradle.properties
A	projecten/melo-android/gradle/gradle-daemon-jvm.properties
A	projecten/melo-android/gradle/libs.versions.toml
A	projecten/melo-android/gradle/wrapper/gradle-wrapper.jar
A	projecten/melo-android/gradle/wrapper/gradle-wrapper.properties
A	projecten/melo-android/gradlew
A	projecten/melo-android/gradlew.bat
A	projecten/melo-android/settings.gradle.kts
```

Submodule pointer details:

```diff
diff --git a/projecten/N-Lang b/projecten/N-Lang
index 84f04a9..39441ce 160000
--- a/projecten/N-Lang
+++ b/projecten/N-Lang
@@ -1 +1 @@
-Subproject commit 84f04a91a5cd3cafb9ec7d028595a20836935b8a
+Subproject commit 39441ce570f9275e7ce20e97cb55ae24a0d94d4b
```

Text-file diffs:

```diff
diff --git a/AGENTS.md b/AGENTS.md
index 76bfdb7..3859f19 100644
--- a/AGENTS.md
+++ b/AGENTS.md
@@ -7,2 +7,3 @@
 
+- **Finish the requested work**: Keep working until the user's entire request is finished and verified. Never stop at a partial result or hand work back unfinished unless the user has explicitly granted permission to stop. If blocked, resolve the blocker where possible and continue independent work; if the blocker requires the user, explain it and ask for the necessary input or explicit permission to stop.
 - **No unsolicited mock-ups**: Never offer or create mock-ups, visual companions, wireframes, or design-only prototypes unless the user explicitly asks for them. When the user asks to build or improve something, work directly in the real project.
```

## Registered Codex worktrees

C:/Users/Daniël/Desktop/Codex — HEAD=cfbb4bed2f5d5c24c349ec364bd612ac777a9f04 — branch=refs/heads/codex/share-global-skills-and-handoff
C:/Users/Daniël/.codex/worktrees/fa1e/Codex — HEAD=76b5ceea417c0a73e4aa9dd77f3fb9db00177a38 — detached
C:/Users/Daniël/.t3/worktrees/Codex/t3-087375a9-e77957775c29b1cf — HEAD=66267802d39dfdf3b2428f84fe029cc58874b96d — branch=refs/heads/t3/alt-commando-chicken-kill
C:/Users/Daniël/.t3/worktrees/Codex/t3-430bad90 — HEAD=62035fe1563e257302d47893b83863d856ae5ae4 — detached
C:/Users/Daniël/.t3/worktrees/Codex/t3-47131819-acb5d337ebd37442 — HEAD=66267802d39dfdf3b2428f84fe029cc58874b96d — branch=refs/heads/t3/sgl-kerstactie-website-redesign
C:/Users/Daniël/.t3/worktrees/Codex/t3-a4bb1f14-41b3d9be378a97c6 — HEAD=36fe17fb4b1b542e918e638aee39d9db371d8583 — branch=refs/heads/t3/video-edit-generator
C:/Users/Daniël/.t3/worktrees/Codex/t3-a54c3a59-06be387ae38ecd40 — HEAD=66267802d39dfdf3b2428f84fe029cc58874b96d — branch=refs/heads/t3/ai-shorts-research-scripts
C:/Users/Daniël/.t3/worktrees/Codex/t3-c02266b8-d84d9abc7c185dfb — HEAD=66267802d39dfdf3b2428f84fe029cc58874b96d — branch=refs/heads/t3/revamp-website-and-offer

Uncommitted worktree changes at inventory time:

### `C:\Users\Daniël\.codex\worktrees\fa1e\Codex`

- `?? projecten/control-room/`
### `C:\Users\Daniël\.t3\worktrees\Codex\t3-087375a9-e77957775c29b1cf`

- `?? projecten/natro-macro/`
### `C:\Users\Daniël\.t3\worktrees\Codex\t3-430bad90`

- ` m Website`
- `?? projecten/lantern-post/`
- `?? projecten/veilshard/`
### `C:\Users\Daniël\.t3\worktrees\Codex\t3-47131819-acb5d337ebd37442`

- `?? Kennis/logs/kerstactie-sgl-design-qa.md`
- `?? projecten/kerstactie-sgl/`
### `C:\Users\Daniël\.t3\worktrees\Codex\t3-a4bb1f14-41b3d9be378a97c6`

- `?? projecten/cutlab/`
### `C:\Users\Daniël\.t3\worktrees\Codex\t3-a54c3a59-06be387ae38ecd40`

- `?? Kennis/company/ai-shortform-global-research-2026-11.md`
- `?? Kennis/company/ai-shortform-scripts-2026-11.md`
### `C:\Users\Daniël\.t3\worktrees\Codex\t3-c02266b8-d84d9abc7c185dfb`

- ` m Website`
- `?? Kennis/company/magisdata-content-scripts-2026-11-13.md`
- `?? screenshots/magisdata-desktop-final.png`
- `?? screenshots/magisdata-mobile-verified.png`
- `?? screenshots/magisdata-propositie.png`
- `?? screenshots/magisdata-review-desktop.png`
- `?? screenshots/magisdata-review-mobile.png`
- `?? screenshots/magisdata-review.png`
