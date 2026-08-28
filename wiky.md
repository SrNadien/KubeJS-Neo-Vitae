# NeoVitae KJS — Recipe Types

This addon (NeoVitae KJS) exposes NeoVitae's recipe types to KubeJS, letting you create them via script instead of writing the JSON by hand.

**Requirements:** Minecraft 26.1.2 (NeoForge), NeoVitae 1.1.15+, KubeJS 8.0.4+.

All of the snippets below go in `kubejs/server_scripts`, inside a `ServerEvents.recipes` listener:

```javascript
ServerEvents.recipes(event => {
  event.recipes.neovitae.hellfire_forge(/* ... */)
})
```

---

## How the arguments work

Every recipe type has one or more **constructors** (the positional arguments) plus **builder methods**
for the optional fields. A field named in `snake_case` becomes a `camelCase` builder method, so
`spiritus_boost` is set with `.spiritusBoost(true)` and `ev_cost` with `.evCost(50)`.

Optional fields you never set are simply left out of the recipe JSON, so NeoVitae falls back to its
own defaults. `.id('namespace:path')` works on every recipe, as does removal:

```javascript
event.remove({ id: 'neovitae:hellfire_forge/blood_orb' })
event.remove({ type: 'neovitae:athanor' })
event.remove({ output: 'neovitae:sigil_air' })
```

---

## Hellfire Forge

**Constructor:**
```javascript
event.recipes.neovitae.hellfire_forge(output, inputs[], minDrain, drain)
```

**Example:**
```javascript
event.recipes.neovitae.hellfire_forge(
  '4x minecraft:iron_nugget',
  ['minecraft:iron_ingot', 'minecraft:redstone'],
  64,
  16
).spiritusType('ruina')
```

| Field | Description |
|---|---|
| `output` | Output item stack |
| `inputs` | List of input ingredients |
| `minDrain` | Minimum accumulated will/souls required to craft. **Decimal** — `128.5` is valid |
| `drain` | Will/souls consumed per craft. **Decimal** |
| `spiritusType` | *(optional)* Spiritus type required: `raw`, `ruina`, `nihilum`, `invictus`, `vindicta` |

> `minDrain` and `drain` were integers in the 1.21.1 version of this addon. Recipes written for it
> still work, since whole numbers are valid decimals.

---

## Tabula Vitae

**Constructor:**
```javascript
event.recipes.neovitae.alchemytable(output, input[], syphon, ticks, upgradeLevel)
```

**Example:**
```javascript
event.recipes.neovitae.alchemytable(
  'minecraft:end_crystal',
  ['minecraft:glass_bottle', 'neovitae:reagent_water'],
  100,
  200,
  1
)
```

| Field | Description |
|---|---|
| `output` | Output item stack |
| `input` | List of input ingredients |
| `syphon` | LP drained from the player/network per craft |
| `ticks` | Crafting time in ticks |
| `upgradeLevel` | Minimum table/upgrade level required |

---

## Athanor

**Constructors:**
```javascript
event.recipes.neovitae.athanor(guaranteed_outputs[], inputs[])
event.recipes.neovitae.athanor(guaranteed_outputs[], inputs[], tool)
event.recipes.neovitae.athanor(guaranteed_outputs[], inputs[], tool, chance_outputs[])
event.recipes.neovitae.athanor(guaranteed_outputs[], inputs[], tool, chance_outputs[], spiritus_boost)
```

**Example:**
```javascript
event.recipes.neovitae.athanor(
  ['3x minecraft:raw_gold'],
  ['minecraft:iron_ore'],
  '#neovitae:athanor_tool/explosives',
  [{ item: '1x neovitae:iron_fragment', chance: 0.5 }]
).spiritusBoost(true)
```

| Field | Description |
|---|---|
| `guaranteed_outputs` | *(optional)* List of item stacks always produced |
| `inputs` | List of input ingredients |
| `tool` | *(optional, see below)* Ingredient/tag acting as the required tool |
| `chance_outputs` | *(optional)* List of `{ item, chance }` for probability-based drops |
| `spiritus_boost` | *(optional)* Whether world spiritus boosts the chance outputs. Defaults to `false` |

> **The two-argument form needs NeoVitae 1.1.16 or newer.** The schema lets you leave `tool` out
> because NeoVitae made it optional on `main`, but the published 1.1.15 build still requires it in
> its recipe codec: omitting it there logs `No key tool in MapLike[...]` and the recipe is dropped.
> On 1.1.15, always pass a tool.

> `input_fluid`, `output_fluid` and `spiritus_costs` are not exposed by this schema yet. Write those
> recipes as JSON if you need them.

---

## Alchemy Array

**Constructors:**
```javascript
event.recipes.neovitae.array(texture, baseinput, addedinput)
event.recipes.neovitae.array(output, texture, baseinput, addedinput)
```

Use the three-argument form for **effect arrays**, which produce no item. Passing an empty stack to
the four-argument form is rejected — leave the argument out instead.

**Crafting array:**
```javascript
event.recipes.neovitae.array(
  'neovitae:sigil_air',
  'neovitae:textures/models/alchemyarrays/airsigil.png',
  'neovitae:reagent_air',
  'neovitae:tabula_robur'
)
```

**Effect array:**
```javascript
event.recipes.neovitae.array(
  'neovitae:textures/models/alchemyarrays/updraftarray.png',
  'minecraft:feather',
  'minecraft:phantom_membrane'
).effectType('updraft').evCost(50)
```

| Field | Description |
|---|---|
| `output` | *(optional)* Output item stack. Omit it for effect arrays |
| `texture` | Array texture path, validated as an id (`modid:path`) |
| `baseinput` | Base ingredient placed on the ground |
| `addedinput` | Ingredient added on top of the active array |
| `effect_type` | *(optional)* Array effect. Defaults to `crafting` |
| `ev_cost` | *(optional)* EV consumed by the array. Defaults to `0` |

Effect types: `crafting`, `binding`, `bounce`, `spike`, `updraft`, `movement`, `day`, `night`,
`elevator`, `repulsion`, `collection`, `light`, `furnace`, `rain`, `growth`, `freeze`, `signal`,
`trigger`, `spirit_siphon`, `deflection`, `endless_fountain`, `undertow`, `loyal_friends`, `vortex`,
`imprisonment`, `liquified_experience`.

---

## Ara Vitae

**Constructor:**
```javascript
event.recipes.neovitae.ara_vitae_recipe(output, input, minTier, bloodNeeded, craftSpeed, drainSpeed)
```

**Example:**
```javascript
event.recipes.neovitae.ara_vitae_recipe(
  'minecraft:campfire',
  '#c:gems/diamond',
  0,
  2000,
  10,
  0
).copyInputComponents(true)
```

| Field | Description |
|---|---|
| `output` | Output item stack |
| `input` | Input ingredient |
| `minTier` | Minimum altar tier required (0-5) |
| `bloodNeeded` | Total EV required to craft |
| `craftSpeed` | EV consumed per craft tick |
| `drainSpeed` | Max EV drained from the altar per tick |
| `copyInputComponents` | *(optional)* Copy the input's data components onto the output. Defaults to `false` |

---

## Known limitations

- The Athanor's `input_fluid`, `output_fluid` and `spiritus_costs` are not exposed.
- The Athanor's `tool` can only be omitted on NeoVitae 1.1.16+.
- KubeJS 26.1.2-8.0.4 bundles a Better Advanced Tooltips build that crashes on 26.1.2. If your game
  dies at startup with a mixin injection failure in `betteradvancedtooltips`, drop
  `better-advanced-tooltips-2601.1.0-build.9.jar` into `mods/`. This is not caused by this addon.
