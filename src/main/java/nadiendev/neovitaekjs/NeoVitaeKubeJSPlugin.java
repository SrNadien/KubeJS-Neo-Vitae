package nadiendev.neovitaekjs;

import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.ComponentRole;
import dev.latvian.mods.kubejs.recipe.component.CustomObjectRecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.IngredientComponent;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.component.ListRecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.StringComponent;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchemaRegistry;
import dev.latvian.mods.kubejs.util.IntBounds;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Optional;

public class NeoVitaeKubeJSPlugin implements KubeJSPlugin {

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath("neovitae", path);
    }

    public static final RecipeKey<List<Ingredient>> HF_INGREDIENTS =
        ListRecipeComponent.create(IngredientComponent.INGREDIENT, false, false).key("inputs", ComponentRole.INPUT);
    public static final RecipeKey<ItemStack> HF_RESULT =
        ItemStackComponent.ITEM_STACK.key("output", ComponentRole.OUTPUT);
    public static final RecipeKey<Double> HF_MIN_SOULS =
        NumberComponent.DOUBLE.key("minDrain", ComponentRole.OTHER);
    public static final RecipeKey<Double> HF_SOUL_DRAIN =
        NumberComponent.DOUBLE.key("drain", ComponentRole.OTHER);
    public static final RecipeKey<String> HF_SPIRITUS_TYPE =
        StringComponent.STRING.key("spiritusType", ComponentRole.OTHER).defaultOptional();

    public static final RecipeSchema HELLFIRE_FORGE_SCHEMA = new RecipeSchema(
        HF_INGREDIENTS, HF_RESULT, HF_MIN_SOULS, HF_SOUL_DRAIN, HF_SPIRITUS_TYPE
    ).constructor(HF_RESULT, HF_INGREDIENTS, HF_MIN_SOULS, HF_SOUL_DRAIN);

    public static final RecipeKey<List<Ingredient>> TV_INPUT =
        ListRecipeComponent.create(IngredientComponent.INGREDIENT, false, false).key("input", ComponentRole.INPUT);
    public static final RecipeKey<ItemStack> TV_OUTPUT =
        ItemStackComponent.ITEM_STACK.key("output", ComponentRole.OUTPUT);
    public static final RecipeKey<Integer> TV_SYPHON =
        NumberComponent.INT.key("syphon", ComponentRole.OTHER);
    public static final RecipeKey<Integer> TV_TICKS =
        NumberComponent.INT.key("ticks", ComponentRole.OTHER);
    public static final RecipeKey<Integer> TV_UPGRADE_LEVEL =
        NumberComponent.INT.key("upgradeLevel", ComponentRole.OTHER);

    public static final RecipeSchema TABULA_VITAE_SCHEMA = new RecipeSchema(
        TV_INPUT, TV_OUTPUT, TV_SYPHON, TV_TICKS, TV_UPGRADE_LEVEL
    ).constructor(TV_OUTPUT, TV_INPUT, TV_SYPHON, TV_TICKS, TV_UPGRADE_LEVEL);

    public static final RecipeKey<Ingredient> AT_TOOL =
        IngredientComponent.INGREDIENT.key("tool", ComponentRole.INPUT).defaultOptional();
    public static final RecipeKey<List<Ingredient>> AT_INPUTS =
        ListRecipeComponent.create(IngredientComponent.INGREDIENT, false, false).key("inputs", ComponentRole.INPUT);
    public static final RecipeKey<List<ItemStack>> AT_GUARANTEED_OUTPUTS =
        ListRecipeComponent.create(ItemStackComponent.ITEM_STACK, false, false, IntBounds.OPTIONAL, Optional.empty())
            .key("guaranteed_outputs", ComponentRole.OUTPUT)
            .optional(List.of());

    public static final CustomObjectRecipeComponent AT_CHANCE_ENTRY = RecipeComponent.builder(
        new CustomObjectRecipeComponent.Key("item", ItemStackComponent.ITEM_STACK),
        new CustomObjectRecipeComponent.Key("chance", NumberComponent.DOUBLE)
    );
    public static final RecipeKey<List<List<CustomObjectRecipeComponent.Value>>> AT_CHANCE_OUTPUTS =
        ListRecipeComponent.create(AT_CHANCE_ENTRY, false, false, IntBounds.OPTIONAL, Optional.empty())
            .key("chance_outputs", ComponentRole.OUTPUT)
            .optional(List.of());

    public static final RecipeKey<Boolean> AT_SPIRITUS_BOOST =
        BooleanComponent.BOOLEAN.key("spiritus_boost", ComponentRole.OTHER).optional(false);

    public static final RecipeSchema ATHANOR_SCHEMA = new RecipeSchema(
        AT_INPUTS, AT_GUARANTEED_OUTPUTS, AT_TOOL, AT_CHANCE_OUTPUTS, AT_SPIRITUS_BOOST
    )
        .constructor(AT_GUARANTEED_OUTPUTS, AT_INPUTS)
        .constructor(AT_GUARANTEED_OUTPUTS, AT_INPUTS, AT_TOOL)
        .constructor(AT_GUARANTEED_OUTPUTS, AT_INPUTS, AT_TOOL, AT_CHANCE_OUTPUTS)
        .constructor(AT_GUARANTEED_OUTPUTS, AT_INPUTS, AT_TOOL, AT_CHANCE_OUTPUTS, AT_SPIRITUS_BOOST);

    public static final RecipeKey<String> AA_TEXTURE =
        StringComponent.ID.key("texture", ComponentRole.OTHER);
    public static final RecipeKey<Ingredient> AA_BASE_INPUT =
        IngredientComponent.INGREDIENT.key("baseinput", ComponentRole.INPUT);
    public static final RecipeKey<Ingredient> AA_ADDED_INPUT =
        IngredientComponent.INGREDIENT.key("addedinput", ComponentRole.INPUT);
    public static final RecipeKey<ItemStack> AA_OUTPUT =
        ItemStackComponent.OPTIONAL_ITEM_STACK.key("output", ComponentRole.OUTPUT).optional(ItemStack.EMPTY);
    public static final RecipeKey<String> AA_EFFECT_TYPE =
        StringComponent.STRING.key("effect_type", ComponentRole.OTHER).optional("crafting");
    public static final RecipeKey<Integer> AA_EV_COST =
        NumberComponent.INT.key("ev_cost", ComponentRole.OTHER).optional(0);

    public static final RecipeSchema ALCHEMY_ARRAY_SCHEMA = new RecipeSchema(
        AA_TEXTURE, AA_BASE_INPUT, AA_ADDED_INPUT, AA_OUTPUT, AA_EFFECT_TYPE, AA_EV_COST
    )
        .constructor(AA_TEXTURE, AA_BASE_INPUT, AA_ADDED_INPUT)
        .constructor(AA_OUTPUT, AA_TEXTURE, AA_BASE_INPUT, AA_ADDED_INPUT);

    public static final RecipeKey<Ingredient> AV_INPUT =
        IngredientComponent.INGREDIENT.key("input", ComponentRole.INPUT);
    public static final RecipeKey<ItemStack> AV_OUTPUT =
        ItemStackComponent.ITEM_STACK.key("output", ComponentRole.OUTPUT);
    public static final RecipeKey<Integer> AV_MIN_TIER =
        NumberComponent.INT.key("minTier", ComponentRole.OTHER);
    public static final RecipeKey<Integer> AV_BLOOD_NEEDED =
        NumberComponent.INT.key("bloodNeeded", ComponentRole.OTHER);
    public static final RecipeKey<Integer> AV_CRAFT_SPEED =
        NumberComponent.INT.key("craftSpeed", ComponentRole.OTHER);
    public static final RecipeKey<Integer> AV_DRAIN_SPEED =
        NumberComponent.INT.key("drainSpeed", ComponentRole.OTHER);
    public static final RecipeKey<Boolean> AV_COPY_INPUT_COMPONENTS =
        BooleanComponent.BOOLEAN.key("copyInputComponents", ComponentRole.OTHER).optional(false);

    public static final RecipeSchema ARA_VITAE_SCHEMA = new RecipeSchema(
        AV_INPUT, AV_OUTPUT, AV_MIN_TIER, AV_BLOOD_NEEDED, AV_CRAFT_SPEED, AV_DRAIN_SPEED, AV_COPY_INPUT_COMPONENTS
    ).constructor(AV_OUTPUT, AV_INPUT, AV_MIN_TIER, AV_BLOOD_NEEDED, AV_CRAFT_SPEED, AV_DRAIN_SPEED);

    @Override
    public void registerRecipeSchemas(RecipeSchemaRegistry registry) {
        registry.register(id("hellfire_forge"), HELLFIRE_FORGE_SCHEMA);
        registry.register(id("alchemytable"), TABULA_VITAE_SCHEMA);
        registry.register(id("athanor"), ATHANOR_SCHEMA);
        registry.register(id("array"), ALCHEMY_ARRAY_SCHEMA);
        registry.register(id("ara_vitae_recipe"), ARA_VITAE_SCHEMA);
    }
}
