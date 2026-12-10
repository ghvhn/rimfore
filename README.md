# Rimfore

A multi-tier Minecraft **1.20.1** (**Fabric 0.19.5**) modpack built with [packwiz](https://packwiz.infra.link/).

Pick the tier that fits your PC—every tier shares identical gameplay/server mods so everyone plays together seamlessly.

---

## Quick Install (`.mrpack` — Recommended)

Works natively in **[PrismLauncher](https://prismlauncher.org/)**, **Modrinth App**, and **ATLauncher** (no manual CurseForge downloads required):

1. Download the `.mrpack` for your tier:
   - **High-End PC (Distant Horizons + Complementary Shaders):** [Download `Rimfore_Full_DH.mrpack`](https://raw.githubusercontent.com/ghvhn/rimfore/main/mrpacks/Rimfore_Full_DH.mrpack)
   - **Mid-Range / Laptop with Shaders (Bobby + MakeUp-UltraFast):** [Download `Rimfore_Bobby_Shaders.mrpack`](https://raw.githubusercontent.com/ghvhn/rimfore/main/mrpacks/Rimfore_Bobby_Shaders.mrpack)
   - **Limited PC / Integrated Graphics / Max FPS (Bobby, No Shaders):** [Download `Rimfore_Bobby_NoShaders.mrpack`](https://raw.githubusercontent.com/ghvhn/rimfore/main/mrpacks/Rimfore_Bobby_NoShaders.mrpack)
2. Drag and drop the `.mrpack` straight into **PrismLauncher** (or **Add Instance → Import**—you can also paste the download URL directly into PrismLauncher's Import box).
3. Allocate **6 GB RAM** (`bobby-*` tiers) or **8 GB RAM** (`full-dh` tier) in **Edit Instance → Settings → Java**, then click **Launch**.

---

## Tier Comparison

| Tier | Best For | Distance & Shaders | Recommended RAM | Optional Client Mods |
|---|---|---|---|---|
| **[Full + DH](full-dh/)** | High-end GPUs & CPUs | Distant Horizons `3.4.0` + Iris + Euphoria + Complementary Reimagined `r5.10.1` | 8 GB | Colorwheel *(ON)*, EntityCulling *(ON)*, Presence Footsteps *(ON)*, Falling Leaves *(ON)*, 3D Skin Layers *(ON)*, Not Enough Animations *(ON)*, Visuality *(OFF)*, Sound Physics Remastered *(OFF)*, MakeUp-UltraFast backup shader *(OFF)* |
| **[Bobby + Lite Shaders](bobby-shaders/)** | Mid-range PCs & laptops that want shaders | Bobby `5.0.1.1` + EntityCulling + Iris + MakeUp-UltraFast `9.6b` *(defaults to `shadowless_medium`; shadows optional in-game)* | 6 GB | LambDynamicLights *(ON)*, Continuity *(ON)*, Ambient Environment *(ON)*, Presence Footsteps *(ON)*, Falling Leaves *(ON)*, 3D Skin Layers *(ON)*, Not Enough Animations *(ON)*, Colorwheel *(OFF)*, Sound Physics Remastered *(OFF)*, Complementary Reimagined *(OFF)* |
| **[Bobby — No Shaders](bobby-noshaders/)** | Limited PCs, iGPUs, or maximum FPS | Bobby `5.0.1.1` + EntityCulling *(no Iris/DH; fast native recursive mirrors & portals)* | 6 GB | LambDynamicLights *(ON)*, Continuity *(ON)*, Ambient Environment *(ON)*, Falling Leaves *(ON)*, Presence Footsteps *(ON)*, 3D Skin Layers *(ON)*, Not Enough Animations *(ON)*, Eating Animation *(ON)*, Visuality *(OFF)*, Sound Physics Remastered *(OFF)* |

---

## Auto-Updating Install with Optional Checkboxes (Packwiz + PrismLauncher)

Prefer automatic updates on every launch plus an interactive first-launch checkbox prompt for optional mods?

1. Create a new PrismLauncher instance for **Minecraft 1.20.1** with **Fabric Loader 0.19.5** (**Java 17**).
2. Download the official [`packwiz-installer-bootstrap.jar`](https://github.com/packwiz/packwiz-installer-bootstrap/releases/latest/download/packwiz-installer-bootstrap.jar) directly from the packwiz GitHub release into the instance's `minecraft/` folder.
3. Go to **Edit Instance → Settings → Custom Commands**, enable **Custom Commands**, and set **Pre-launch command** to your tier:
   - **Full + DH:**
     ```text
     "$INST_JAVA" -jar packwiz-installer-bootstrap.jar https://raw.githubusercontent.com/ghvhn/rimfore/main/full-dh/pack.toml
     ```
   - **Bobby + Lite Shaders:**
     ```text
     "$INST_JAVA" -jar packwiz-installer-bootstrap.jar https://raw.githubusercontent.com/ghvhn/rimfore/main/bobby-shaders/pack.toml
     ```
   - **Bobby — No Shaders:**
     ```text
     "$INST_JAVA" -jar packwiz-installer-bootstrap.jar https://raw.githubusercontent.com/ghvhn/rimfore/main/bobby-noshaders/pack.toml
     ```
4. Click **Launch** — pick your optional checkboxes on first launch, and all future modpack updates will sync automatically.
