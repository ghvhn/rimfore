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

## Optional: Enable Automatic Updates (Packwiz + PrismLauncher)

Want your instance to **auto-update** every time you click Launch (and get an interactive checkbox popup for optional client mods)? You can enable this either on an **existing `.mrpack` instance** or on a **brand-new instance**—your saves, server list, waypoints, keybinds (`options.txt`), shader choice (`iris.properties`), and Sodium/DH video settings are marked `preserve = true` and won't be overwritten on update.

### Add Auto-Updates to an Existing `.mrpack` Instance
1. Right-click your Rimfore instance in PrismLauncher → **Folder** (opens `minecraft/`).
2. Download the official [`packwiz-installer-bootstrap.jar`](https://github.com/packwiz/packwiz-installer-bootstrap/releases/latest/download/packwiz-installer-bootstrap.jar) into that `minecraft/` folder.
3. Right-click the instance → **Edit** → **Settings** → **Custom Commands** → check **Custom Commands**, and set **Pre-launch command** to your tier:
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
4. Click **Launch** — any new/updated mods sync automatically, and you can toggle optional mods in the popup prompt.

### Fresh Auto-Updating Install (Without `.mrpack`)
Create a new PrismLauncher instance for **Minecraft 1.20.1** with **Fabric Loader 0.19.5** (**Java 17**), allocate **6–8 GB RAM**, then follow steps 1–4 above. *(Note: On a fresh packwiz-only install, `Croptopia`, `Framework`, and `Refurbished Furniture` may open a one-time CurseForge download prompt.)*
