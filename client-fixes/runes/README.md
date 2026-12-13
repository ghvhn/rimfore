# Rune Crafting Altar recipes for EMI

This client plugin reads the current recipe manager each time EMI builds its index. The altar is the workstation. Each recipe keeps its identifier, both input slots, their alternatives and the result count from the server. The plugin registers no game recipes or hotkeys.

Runes 0.9.13 stores the two ingredients in package-private fields and does not expose them through the standard ingredient list. The plugin shares the recipe's Java package so it can read those fields directly. Recheck the fields and serializer before upgrading Runes.

## Build

Use the Fabric intermediary Minecraft 1.20.1 client, its libraries, Runes 0.9.13 and EMI 1.1.24 on the Java classpath. From this directory, run these commands with JDK 17 or later and an empty build directory.

```sh
javac --release 17 -proc:none -cp "$CLASSPATH" -d build RimforeAltarEmi.java
jar --create --file ../rimfore-runes-1.0.0.jar --date=2026-12-13T00:00:00Z --no-manifest -C . fabric.mod.json -C build net
```

## Check in game

Open the uses of the Rune Crafting Altar. The standard pack includes 18 recipes for nine rune types. Check that coal shows the 8 Fire Rune recipe and blaze powder shows the 16 Fire Rune recipe. Confirm the recipe index refreshes on joining a different server. The plugin needs no server installation.
