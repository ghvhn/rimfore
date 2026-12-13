# Chipped recipes for EMI

The Fabric client plugin reads Chipped 3.0.7 recipes after the server synchronizes its tags. Each workbench gets an EMI tab. Each output has one input slot in the recipe index, with an option for every other item that directly shares a tag. The display keeps the vanilla input visible beside the rotating alternatives.

To rebuild, use JDK 17 and compile `ChippedEmi.java` with `javac --release 17 -proc:none` against the Fabric intermediary Minecraft 1.20.1 client, Minecraft libraries, Chipped 3.0.7 and EMI 1.1.24. Replace the compiled classes in a copy of the adjacent JAR, retaining its Fabric metadata and language files. Update the version and download hashes in each tier before publishing a new build.
