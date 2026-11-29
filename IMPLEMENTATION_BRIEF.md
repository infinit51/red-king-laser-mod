# Build brief — Red King hand energy effect

You are implementing the complete playable Minecraft Fabric mod, not just a scaffold.

## Reference and visual target
Use the user's supplied Blockbench project `model.bbmodel` as the source of truth. It is a Blockbench free-format humanoid/player model with 64x64 texture, groups Waist, Head, Body, Right Arm, Left Arm, Right Leg, Left Leg, and nested Forearm. Its animation is named `Laser_Shoot`, duration 4 seconds, with 12 right-arm keyframes and 10 forearm keyframes. Preserve the supplied geometry, texture, pivots, and keyframe intent. Do not invent a replacement model.

The visual reference is the final moment in the user's video: the Red King releases a gigantic crimson energy mass from the palm/hand. This is NOT a thin straight laser, not a wand projectile, and not a vanilla TNT-like explosion.

## Required experience
- Trigger from the player's hand; no held wand/item required.
- Play the supplied arm wind-up/aim animation, hold the firing pose while the effect is sustained, then return the arm naturally.
- Total sustained discharge target: up to 8 seconds, with a clear wind-up and recovery.
- Build a large volumetric, irregular, turbulent plume: bright scarlet core, red main body, dark crimson/burgundy outer edges, branching/flaring tongues, sparks and smaller particles.
- Strong bloom-like visual glow, launch flash, ongoing pulsing, and a distinct end/fade-out.
- Sound cues for charge, sustained discharge, and finish. Use original/generated sounds or safe placeholders with clear asset paths; never reference absent files silently.
- Impact visual and optional configurable terrain interaction. Terrain interaction must default OFF and be configurable; never silently destroy blocks.
- Client rendering/effect and server-authoritative trigger/state must be separated correctly for multiplayer. Other players should see the effect.
- Include sensible cooldown and configuration, and explain controls in README.
- Handle cancellation/death/world change/disconnect safely.

## Project constraints
- Minecraft 26.3, Fabric Loader 0.20.1, Fabric API 0.167.0+26.3, Java 25.
- Keep source clean and build reproducibly using the existing GitHub Actions workflow.
- Do not claim completion until the Gradle build passes. Fix build errors, rerun, and inspect the artifact.
- If an API needed for the supplied Blockbench free-format model is not directly supported in vanilla player rendering, implement a faithful custom client-side arm overlay/model renderer or explain the exact remaining limitation; do not pretend a generic player animation is using the model.

## Completion checklist
1. The actual .bbmodel and embedded texture are present in repository assets.
2. Trigger and network synchronization work.
3. Supplied arm animation is represented in-game and correctly held during firing.
4. Energy plume, sparks, glow, sound, and impact are implemented.
5. Configuration defaults are safe and documented.
6. Gradle build passes and the built JAR is attached as an Actions artifact.
7. README gives installation, controls, dependencies, configuration, and known limitations.

Work through all checklist items. Report only verified results; clearly list anything still incomplete.
