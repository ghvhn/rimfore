# Twilight Forest Aurora Fix

The optional Intel driver workaround for Rimfore uses the aurora fragment shader from [The Twilight Forest Unofficial 1.4.7](https://github.com/marlester-dev/twilightforest-unofficial) for Fabric 1.20.1. See the [upstream license](LICENSE_twilightforest-fabric-1.20.1).

On December 13, 2026, the shader's gradient function was changed to write to a float array and reconstruct the vector. This avoids an indexed vector assignment that can crash the Intel graphics driver during shader linking.

The client JAR contains only Fabric metadata and the modified GLSL source at `assets/twilightforest/shaders/core/aurora/aurora.fsh`. Keep it outside the tier directories so only clients that select the option download it.
