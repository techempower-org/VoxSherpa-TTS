# Upstream sync triage (2026-12-16)

Fork: `techempower-org/VoxSherpa-TTS` · upstream: `CodeBySonu95/VoxSherpa-TTS` (`main`) · owner: **nebula-management** (lexicon catalog).

**Measured 2026-12-16:** fork `main` 9f1dfe2 is **91 behind / 40 ahead** of `upstream/main` (the fork-drift CHECK counted 91/23 on 2026-12-15). Merge base `d96cd926ce`.

## Why the count is high

The 2026-11-12 sync (#5) was a **squash** of upstream into the fork ("merge upstream/main, keep engine layer"). A squash keeps the content but not the ancestry, so every upstream commit before it still counts as "behind". The table below judges each commit by its content, not its ancestry.

## What this fork is for

The **engine AAR** (`engine-lib`, published through JitPack as `com.github.techempower-org:VoxSherpa-TTS`) is what consumers use (Candela pins `v2.8.0`). The AAR compiles only these classes from `app/src/main/java` (`engine-lib/build.gradle`): `KokoroEngine`, `VoiceEngine`, `KittenEngine`, `SupertonicEngine`, `Sonic`, `AudioEmotionHelper`, `KokoroVoiceHelper`, `GenerationParams`. Upstream's app (UI, resources, website, release CI) is not shipped from this fork.

## Summary

| Verdict | Commits |
|---|---|
| In the fork already (content identical, or our own work upstreamed) | 6 |
| **Later**, tracked: zh Kokoro crash fix, issue #8 (corrected 12-22: the code port is already on main since #5; open: a zh load test on a device) | 2 |
| Skip, engine-relevant with a reason (V4.0 rewrite, MMS, HTTP-API docs) | 5 |
| Skip: app only, upstream CI, upstream docs/website, merge commits | 78 |
| **Pick now** | **0** |

How it was checked: for each upstream commit that touches an AAR class, its patch was applied (`git apply --check`, forward, reverse and `--3way`) to a clean worktree at fork `main`; for `GenerationParams.java` and `Sonic.java` the final files are identical; `KittenEngine` and `SupertonicEngine` are fork-only. No upstream commit touching an AAR class is left unclassified.

## Policy

- No whole merge; a sync is a cherry-pick split (fork-drift CHECK). The engine API stays ours: consumers pin it.
- Engine fixes from upstream are ported one PR each, with a test, when a consumer needs them.
- Re-triage within 30 days, as a new dated file; don't edit this one.

## Per commit (oldest first)

| Commit | Date | Upstream subject | Verdict |
|---|---|---|---|
| `703deec` | 2026-05-09 | feat(engine): expose setSilenceScale on KokoroEngine for runtime tuning | **in the fork already**: our own engine knobs, upstreamed from this fork (PRs 16, 17) |
| `a319d2b` | 2026-05-08 | feat(engine): expose setNoiseScale + setNoiseScaleW for runtime tuning (storyvox | **in the fork already**: our own engine knobs, upstreamed from this fork (PRs 16, 17) |
| `ae6ca4c` | 2026-05-10 | Merge pull request #16 from jphein/upstream-pr/kokoro-silence-scale | **in the fork already**: our own engine knobs, upstreamed from this fork (PRs 16, 17) |
| `619650a` | 2026-05-10 | Merge pull request #17 from jphein/upstream-pr/voice-engine-noise-scale | **in the fork already**: our own engine knobs, upstreamed from this fork (PRs 16, 17) |
| `8d32aa0` | 2026-05-10 | Update README.md | skip: upstream's docs and website |
| `c7e2c84` | 2026-05-10 | Update index.html | skip: upstream's docs and website |
| `1a9b661` | 2026-05-11 | Merge pull request #24 from CodeBySonu95/main | skip: merge commit (its content is judged in the commits it merges) |
| `430e8fc` | 2026-05-11 | Merge pull request #25 from CodeBySonu95/engine-lib | skip: merge commit (its content is judged in the commits it merges) |
| `a7dc116` | 2026-05-13 | Chinese Voice crash fix | **have** (corrected 12-22: merged in #5): zh Kokoro crash fix; the app ships `tts_frontend.zip`, AAR consumers supply their own; #8 keeps the zh load test |
| `193b690` | 2026-05-13 | Chinese Voice crash fix | **have** (corrected 12-22: merged in #5): zh Kokoro crash fix; the app ships `tts_frontend.zip`, AAR consumers supply their own; #8 keeps the zh load test |
| `2741b9e` | 2026-05-22 | Create README.md | skip: upstream's docs and website |
| `3c934a3` | 2026-05-22 | Create VERSIONS.md | skip: upstream's docs and website |
| `27ac037` | 2026-05-22 | Create CHANGELOG.md | skip: upstream's docs and website |
| `4fe163b` | 2026-05-22 | Update README.md | skip: upstream's docs and website |
| `bb2c1fd` | 2026-05-23 | Update CHANGELOG.md | skip: upstream's docs and website |
| `67a9b6f` | 2026-05-25 | Create CONTRIBUTING.md | skip: upstream's docs and website |
| `3db7523` | 2026-06-01 | Update README.md | skip: upstream's docs and website |
| `e78329e` | 2026-06-02 | Create copy_models.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `8925c27` | 2026-06-02 | Delete .github/workflows/copy_models.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `655a664` | 2026-06-02 | Create add_more_voices.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `eb562ec` | 2026-06-02 | Delete .github/workflows/add_more_voices.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `011045c` | 2026-06-02 | Create create_language_releases.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `2938bd0` | 2026-06-02 | Update release.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `b85fcd9` | 2026-06-02 | Update create_language_releases.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `55ccc33` | 2026-06-02 | Update create_language_releases.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `8be5584` | 2026-06-02 | Update create_language_releases.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `15f7eb7` | 2026-06-06 | Add website to docs folder and update root index.html | skip: upstream's docs and website |
| `58f6926` | 2026-06-06 | Rewrite root index.html with professional design | skip: upstream's docs and website |
| `6442dd8` | 2026-06-07 | Upgrade website to premium glassmorphism design with better mobile responsivenes | skip: upstream's docs and website |
| `3a18ae9` | 2026-06-07 | Update create_language_releases.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `36214a5` | 2026-06-07 | Update create_language_releases.yml | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `2ea6fc4` | 2026-06-09 | Integrate GitHub Releases API, fix navigation links, and add Documentation/Credi | skip: upstream's docs and website |
| `61a4640` | 2026-06-10 | Final Polish: Fix home links, connect to sonusingh9572 repo, improve credits wit | skip: upstream's docs and website |
| `c0536e3` | 2026-06-16 | feat: add MMS TTS support (1100+ languages) | **skip**: MMS (VITS, 1100+ languages) support in `VoiceEngine`; no consumer of this fork uses MMS. Revisit if one does |
| `4271b06` | 2026-06-16 | Delete .github/workflows/create_language_releases.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `4ae0b6d` | 2026-06-16 | Update release.yml | skip: upstream's release CI (this fork publishes through JitPack) |
| `4ed98ba` | 2026-06-16 | feat: add MMS opt-in toggle in Settings | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `1390ad2` | 2026-06-16 | Fix preview buffering UI and init call order | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `81a9e60` | 2026-06-16 | fix: show 'MMS' label for MMS models, sync catalog on tab resume | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `e7f2dd0` | 2026-06-16 | Merge pull request #34 from CodeBySonu95/main | skip: merge commit (its content is judged in the commits it merges) |
| `668cf8e` | 2026-06-16 | Merge pull request #33 from willwade/feat/mms-tts-support | **skip**: MMS (VITS, 1100+ languages) support in `VoiceEngine`; no consumer of this fork uses MMS. Revisit if one does |
| `bd40d4b` | 2026-06-16 | Update release.yml | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `fa6141c` | 2026-06-29 | Merge pull request #36 from CodeBySonu95/alpha | skip: merge commit (its content is judged in the commits it merges) |
| `68d9988` | 2026-06-29 | Update build.gradle | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `9bb0795` | 2026-07-22 | Update GenerationParams.java | **in the fork already**: `GenerationParams.java` is identical on both sides |
| `155e3c5` | 2026-07-30 | Update GenerationParams.java | **in the fork already**: `GenerationParams.java` is identical on both sides |
| `13c967e` | 2026-07-30 | Update README.md | skip: upstream's docs and website |
| `e34889d` | 2026-07-30 | Update index.html | skip: upstream's docs and website |
| `5487935` | 2026-07-30 | Update CHANGELOG.md | skip: upstream's docs and website |
| `76ef3ee` | 2026-07-30 | Update CHANGELOG.md | skip: upstream's docs and website |
| `5bade4a` | 2026-07-30 | Update VERSIONS.md | skip: upstream's docs and website |
| `2470b9f` | 2026-08-03 | V4.0 Update | **skip**: V4.0 app rewrite (engine classes rewritten, 244/354 lines); our engine API is the one consumers pin, so adopting it is a migration, not a sync |
| `bca3522` | 2026-08-03 | VoxSherpa-TTS V4.1 Update | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `6f4d2ca` | 2026-08-03 | Update build.gradle | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `369a4f4` | 2026-08-03 | Update GenerateFragmentActivity.java | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `5a1b991` | 2026-08-03 | Update LibraryFragmentActivity.java | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `fd859a9` | 2026-08-03 | Update ModelsFragmentActivity.java | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `885a77f` | 2026-08-03 | Update SettingFragmentActivity.java | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `dabd89e` | 2026-08-03 | Update MainActivity.java | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `b46398c` | 2026-08-03 | Update AndroidManifest.xml | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `371a81c` | 2026-08-03 | Update TtssettingsActivity.java | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `5677c8d` | 2026-08-03 | Add files via upload | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `0c745fe` | 2026-08-03 | Rename ic_launcher.png to ic_launcher2.png | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `46ed56e` | 2026-08-03 | Rename ic_launcher2.png to ic_launcher.png | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `5ed3617` | 2026-08-03 | Delete app/src/main/res/mipmap-xhdpi/ic_launcher.png | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `7373e36` | 2026-08-03 | Create mipmap-xhdpi | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `ef8d6ef` | 2026-08-03 | Delete app/src/main/res/mipmap-xhdpi | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `ba200f0` | 2026-08-03 | Create Text.txt | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `3ed9847` | 2026-08-03 | Add files via upload | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `79bd89e` | 2026-08-03 | Delete app/src/main/res/mipmap-xhdpi/Text.txt | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `61f7da0` | 2026-08-03 | Add files via upload | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `7ea0cef` | 2026-08-03 | Update setting_fragment.xml | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `f195a7e` | 2026-08-03 | Merge pull request #39 from CodeBySonu95/alpha | skip: merge commit (its content is judged in the commits it merges) |
| `6e4dc6d` | 2026-08-03 | Update README.md | skip: upstream's docs and website |
| `5f3ca41` | 2026-08-03 | Update README.md | skip: upstream's docs and website |
| `4dff401` | 2026-08-03 | Update README.md | skip: upstream's docs and website |
| `c423c00` | 2026-08-06 | Add professional guide for converting Piper models to Sherpa-onnx ready format v | skip: upstream's docs and website |
| `0891dee` | 2026-08-10 | Update VERSIONS.md | skip: upstream's docs and website |
| `54548b2` | 2026-08-10 | Update VERSIONS.md | skip: upstream's docs and website |
| `df17385` | 2026-08-10 | Update VoxMediaService.java | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `a3a759d` | 2026-08-13 | Update website: clean models section with Piper samples link & license warning,  | skip: upstream's docs and website |
| `cc20720` | 2026-08-23 | Refresh credits and link available Piper models | skip: upstream's docs and website |
| `29a24d9` | 2026-08-23 | List currently available Piper models in credits | skip: upstream's docs and website |
| `f73dae2` | 2026-08-23 | Fix Piper model links to use Hugging Face tree paths | skip: upstream's docs and website |
| `53ac90c` | 2026-08-23 | Keep credits page focused on attribution | skip: upstream's docs and website |
| `cdb6843` | 2026-08-23 | Update index.html | skip: upstream's docs and website |
| `806e92f` | 2026-09-05 | Format and update AndroidManifest.xml | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `a512445` | 2026-09-06 | Update AndroidManifest.xml | skip: app only (UI, resources, assets, build); not in the engine AAR |
| `7f05a35` | 2026-09-06 | Merge pull request #45 from kazemcodes/main | skip: merge commit (its content is judged in the commits it merges) |
| `d65ba32` | 2026-11-30 | docs(http): add Local HTTP Server user & developer docs and website guide | **skip**: docs for the app's Local HTTP API, a feature this fork does not carry |
| `9e52326` | 2026-11-30 | docs(http): update Local HTTP Server docs to v2 with beta pre-release notice | **skip**: docs for the app's Local HTTP API, a feature this fork does not carry |
