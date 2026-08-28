KubeJS Neo Vita

KubeJS Neo Vitae is a KubeJS addon for NeoVitae that exposes its custom recipe types to server scripts, so pack authors can add, remove, and customize recipes without touching JSON by hand.

Features

- Full KubeJS recipe builders for all of NeoVitae's machines
- Standard event.recipes.remove(...) / .id(...) support like any other KubeJS recipe type
- No extra configuration needed, just drop the jar alongside NeoVitae and KubeJS

Supported Recipe Types

- Hellfire Forge
- Tabula Vitae
- Athanor
- Alchemy Array
- Ara Vitae

Full function signatures, field descriptions and examples are in the wiki: [LINK TO WIKI]

Requirements

- Minecraft 26.1.2 (NeoForge)
- NeoVitae 1.1.15 or newer
- KubeJS 8.0.4 or newer

Installation

1. Install NeoVitae and KubeJS
2. Drop this jar in your mods folder
3. Write your recipes in kubejs/server_scripts

Notes

input_fluid / output_fluid / spiritus_costs for the Athanor are not yet implemented in this schema.
