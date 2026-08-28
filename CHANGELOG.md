# Changelog

The top section is what goes in the CurseForge file upload box. The rest is the project page history.

---

## 0.0.1 — 26.1.2

Port to Minecraft 26.1.2. First build of the addon for the 26.1 line; the recipe types and their
script signatures stay the same as the 1.21.1 release except where NeoVitae itself changed a field.

**Changed**

- Minecraft 26.1.2, NeoForge 26.1.2.97, Java 25, Gradle 9.2.1, ModDevGradle 2.0.143 (NeoGradle 7
  does not understand 26.1's version format). Parchment uses the 1.21.11 mappings, which is what
  26.1.2 builds against.
- KubeJS 26.1.2-8.0.4 and Rhino 2101.2.8-build.91, against NeoVitae 26.1.2-1.1.15.
- `ResourceLocation` is `Identifier`, so schema ids are built with `Identifier.fromNamespaceAndPath`.
- Recipe components are no longer indirected through `.instance()`: `IngredientComponent.INGREDIENT`
  and `ItemStackComponent.ITEM_STACK` are passed straight to `ListRecipeComponent.create`.
- JEI, Modonomicon and GeckoLib are gone from the compile classpath. Nothing in this addon touched
  them; JEI is kept as a dev-runtime mod only.
- Mod dependency ranges in `neoforge.mods.toml` are real ranges now (`[26.1.2,)`, `[8.0.4,)`,
  `[1.1.15,)`) instead of exact-version strings.

**Recipe schema changes, tracking NeoVitae 26.1.2**

- Hellfire Forge: `minDrain` and `drain` are decimals now, not integers. New optional `spiritusType`
  (`raw`, `ruina`, `nihilum`, `invictus`, `vindicta`).
- Athanor: `guaranteed_outputs` and `tool` became optional upstream, so the key order was rebuilt —
  KubeJS refuses a schema whose required keys sit behind optional ones. Explicit constructors keep
  the original call shape, `athanor(guaranteed_outputs, inputs, tool?, chance_outputs?)`. New
  optional `spiritus_boost`.
- Alchemy Array: `texture` validates as an id. `output` is optional, with a new three-argument
  constructor `array(texture, baseinput, addedinput)` for effect arrays that produce no item. New
  optional `effect_type` (defaults to `crafting`) and `ev_cost`.
- Ara Vitae: new optional `copyInputComponents`.
- Tabula Vitae: unchanged.

**Fixed**

- Optional list keys (`chance_outputs`, `guaranteed_outputs`) rejected their own empty default.
  `ListRecipeComponent` defaults to `IntBounds` with a minimum of one, so an omitted list failed
  validation before the recipe was ever written; they now use `IntBounds.OPTIONAL`.
- An Alchemy Array with no output failed the same way, because `ItemStackComponent.ITEM_STACK` does
  not accept an empty stack. The key uses `OPTIONAL_ITEM_STACK`.

**Known limitations**

- The Athanor's `input_fluid`, `output_fluid` and `spiritus_costs` are still not exposed. Item
  results were confirmed to round-trip through 26.1's `ItemStackTemplate`, but the equivalent for
  `FluidStackTemplate` was not, and a mismatch would fail silently at recipe load.
- Omitting the Athanor's `tool` needs NeoVitae 1.1.16 or newer. In 1.1.15, the published build, the
  field is still required by the recipe codec even though the schema allows leaving it out.
- KubeJS 26.1.2-8.0.4 bundles Better Advanced Tooltips build.8, which is compiled for 1.21.5 and
  crashes the game on 26.1.2 with a mixin injection failure. The dev runtime pins build.9; a pack
  hitting this needs the same jar in `mods/` until KubeJS updates what it bundles.
