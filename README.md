# Rimfore

A multi-tier Minecraft **1.20.1** (**Fabric 0.19.5**) modpack built with [packwiz](https://packwiz.infra.link/).

Pick the tier that fits your PC—every tier shares identical gameplay/server mods so everyone plays together seamlessly.

---

## Quick Install (`.mrpack` — Recommended)

Works natively in **[PrismLauncher](https://prismlauncher.org/)**, **Modrinth App**, and **ATLauncher** (no manual CurseForge downloads required):

1. Download the `.mrpack` for your tier:
   - **High-End PC — Multiplayer (Distant Horizons + Complementary Shaders):** [Download `Rimfore_Full_DH.mrpack`](https://raw.githubusercontent.com/ghvhn/rimfore/main/mrpacks/Rimfore_Full_DH.mrpack)
   - **Mid-Range / Laptop with Shaders — Multiplayer (Bobby + MakeUp-UltraFast):** [Download `Rimfore_Bobby_Shaders.mrpack`](https://raw.githubusercontent.com/ghvhn/rimfore/main/mrpacks/Rimfore_Bobby_Shaders.mrpack)
   - **Limited PC / Integrated Graphics / Max FPS — Multiplayer (Bobby, No Shaders):** [Download `Rimfore_Bobby_NoShaders.mrpack`](https://raw.githubusercontent.com/ghvhn/rimfore/main/mrpacks/Rimfore_Bobby_NoShaders.mrpack)
   - **Singleplayer / LAN & Dedicated Server (Full Worldgen + DH + Shaders):** [Download `Rimfore_Full_Worldgen.mrpack`](https://raw.githubusercontent.com/ghvhn/rimfore/main/mrpacks/Rimfore_Full_Worldgen.mrpack)
2. Drag and drop the `.mrpack` straight into **PrismLauncher** (or **Add Instance → Import**—you can also paste the download URL directly into PrismLauncher's Import box).
3. Configure **RAM & Garbage Collector** in **Edit Instance → Settings → Java** (`.mrpack` files cannot set launcher JVM flags automatically):
   - **Memory:** Set **Maximum memory allocation** to **6144 MiB (6 GB)** for `bobby-*` tiers or **8192 MiB (8 GB)** for `full-dh` / `full-worldgen`.
   - **Java arguments** *(strongly recommended to eliminate lag spikes & stutter)*:
     - **PrismLauncher default Java** *(Microsoft OpenJDK 17 / Adoptium Temurin 17)*:
       ```text
       -XX:+UseShenandoahGC -XX:+UseStringDeduplication
       ```
     - **Oracle JDK 17 fallback** *(if you see an unsupported option error on launch)*:
       ```text
       -XX:+UseG1GC -XX:+UnlockExperimentalVMOptions -XX:G1NewSizePercent=20 -XX:G1ReservePercent=20 -XX:MaxGCPauseMillis=50 -XX:G1HeapRegionSize=32M
       ```
4. Click **Launch**.

---

## Chipped recipes in EMI

All four tiers show recipes for Chipped's seven workbenches. Hover over a decorative block and press **R** to find its recipe. Press **U** on a plain block to see what you can make with it. For example, a dark oak door has 19 designs at the Carpenters Table. Pick one of the inputs shown on the left.

## Rune Crafting Altar recipes in EMI

Click a rune in EMI to see its recipes, including how many the altar makes. Press **U** over the Rune Crafting Altar to browse all of its recipes, or over an ingredient to see what it can make. For example, cobblestone and coal make 8 Fire Runes at the altar. The plugin reads recipes from the current world or server and runs entirely on the client.

## Intel graphics startup crash

If Rimfore crashes while starting on Intel graphics, select **Intel Driver Fix (Twilight Forest)** in the Packwiz optional mods window. For a fresh PrismLauncher import, look for `intel-driver-fix-twilightforest-aurora-1.0.0.jar` in the optional files list. Leave it unchecked if the game starts normally.

The [fix](client-fixes/) applies to all four tiers, including Bobby No Shaders. Twilight Forest loads its own aurora shader even when shader packs are off. The fix runs only on the client and leaves the installed graphics driver unchanged.

## Tier Comparison

| Tier | Best For | Distance & Shaders | Recommended RAM | Optional Client Mods |
|---|---|---|---|---|
| **[Full + DH](full-dh/)** | High-end GPUs & CPUs | Distant Horizons `3.4.0` + Iris + Euphoria + Complementary Reimagined `r5.10.1` | 8 GB | Modpack Update Checker *(ON)*, Colorwheel *(ON)*, EntityCulling *(ON)*, Presence Footsteps *(ON)*, Falling Leaves *(ON)*, 3D Skin Layers *(ON)*, Not Enough Animations *(ON)*, Visuality *(OFF)*, Sound Physics Remastered *(OFF)*, MakeUp-UltraFast backup shader *(OFF)* |
| **[Bobby + Lite Shaders](bobby-shaders/)** | Mid-range PCs & laptops that want shaders | Bobby `5.0.1.1` + EntityCulling + Iris + MakeUp-UltraFast `9.6b` *(defaults to `shadowless_medium`; shadows optional in-game)* | 6 GB | Modpack Update Checker *(ON)*, LambDynamicLights *(ON)*, Continuity *(ON)*, Ambient Environment *(ON)*, Presence Footsteps *(ON)*, Falling Leaves *(ON)*, 3D Skin Layers *(ON)*, Not Enough Animations *(ON)*, Colorwheel *(OFF)*, Sound Physics Remastered *(OFF)*, Complementary Reimagined *(OFF)* |
| **[Bobby — No Shaders](bobby-noshaders/)** | Limited PCs, iGPUs, or maximum FPS | Bobby `5.0.1.1` + EntityCulling *(no Iris/DH; fast native recursive mirrors & portals)* | 6 GB | Modpack Update Checker *(ON)*, LambDynamicLights *(ON)*, Continuity *(ON)*, Ambient Environment *(ON)*, Falling Leaves *(ON)*, Presence Footsteps *(ON)*, 3D Skin Layers *(ON)*, Not Enough Animations *(ON)*, Eating Animation *(ON)*, Visuality *(OFF)*, Sound Physics Remastered *(OFF)* |
| **[Singleplayer & Server — Full Worldgen](full-worldgen/)** | Singleplayer / LAN worlds & dedicated server hosting | Full + DH stack **plus** all 14 worldgen/structure mods (`Terralith`, `YUNG's` suite, `Structory`, `Explorify`, `Explorations`, `Formations`, `Trek`, `Dungeons Arise: Seven Seas`, `Noisium`) and server-side `C2ME` + `Chunky` | 8 GB | Same optional client mods as Full + DH |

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
   - **Singleplayer & Server — Full Worldgen:**
     ```text
     "$INST_JAVA" -jar packwiz-installer-bootstrap.jar https://raw.githubusercontent.com/ghvhn/rimfore/main/full-worldgen/pack.toml
     ```
4. Click **Launch** — any new/updated mods sync automatically, and you can toggle optional mods in the popup prompt.

### Fresh Auto-Updating Install (Without `.mrpack`)
Create a new PrismLauncher instance for **Minecraft 1.20.1** with **Fabric Loader 0.19.5** (**Java 17**), configure RAM & Java arguments as in Quick Install step 3, then follow steps 1–4 above. *(Note: On a fresh packwiz-only install, `Croptopia`, `Framework`, and `Refurbished Furniture` may open a one-time CurseForge download prompt.)*

---

## Hosting a Dedicated Server (Packwiz)

The `full-worldgen` tier includes all server-side worldgen mods plus `C2ME` (pre-configured for Immersive Portals) and `Chunky` marked `side = "server"`, while automatically skipping client-only rendering/shader mods:

1. Set up a **Fabric 0.19.5** server for **Minecraft 1.20.1** (**Java 21** — the server mods crash on Java 17). In your server folder, download the Fabric server launcher:
   ```text
   curl -OJ https://meta.fabricmc.net/v2/versions/loader/1.20.1/0.19.5/1.1.2/server/jar
   ```
   In Windows PowerShell, type `curl.exe` instead of `curl`.
2. Download [`packwiz-installer-bootstrap.jar`](https://github.com/packwiz/packwiz-installer-bootstrap/releases/latest/download/packwiz-installer-bootstrap.jar) into your server folder and run:
   ```text
   java -jar packwiz-installer-bootstrap.jar -g -s server https://raw.githubusercontent.com/ghvhn/rimfore/main/full-worldgen/pack.toml
   ```
3. Start the server:
   ```text
   java -Xmx8G -jar fabric-server-mc.1.20.1-loader.0.19.5-launcher.1.1.2.jar nogui
   ```
   The first start pauses at `EULA:`. Read [Minecraft's EULA](https://account.mojang.com/documents/minecraft_eula). If you accept it, type `true` and press Enter. It only asks once.
4. To update later, stop the server, run step 2 again, then start it.
