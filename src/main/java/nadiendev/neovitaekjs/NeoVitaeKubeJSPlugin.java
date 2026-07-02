package nadiendev.neovitaekjs;

import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ComponentRole;
import dev.latvian.mods.kubejs.recipe.component.CustomObjectRecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.FluidStackComponent;
import dev.latvian.mods.kubejs.recipe.component.IngredientComponent;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.component.ListRecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.StringComponent;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchemaRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.List;

public class NeoVitaeKubeJSPlugin implements KubeJSPlugin {

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("neovitae", path);
    }

    public static final RecipeKey<List<Ingredient>> HF_INGREDIENTS =
        ListRecipeComponent.create(IngredientComponent.INGREDIENT.instance(), false, false).key("inputs", ComponentRole.INPUT);
    public static final RecipeKey<ItemStack> HF_RESULT =
        ItemStackComponent.ITEM_STACK.key("output", ComponentRole.OUTPUT);
    public static final RecipeKey<Integer> HF_MIN_SOULS =
        NumberComponent.INT.key("minDrain", ComponentRole.OTHER);
    public static final RecipeKey<Integer> HF_SOUL_DRAIN =
        NumberComponent.INT.key("drain", ComponentRole.OTHER);

    public static final RecipeSchema HELLFIRE_FORGE_SCHEMA = new RecipeSchema(
        HF_INGREDIENTS, HF_RESULT, HF_MIN_SOULS, HF_SOUL_DRAIN
    ).constructor(HF_RESULT, HF_INGREDIENTS, HF_MIN_SOULS, HF_SOUL_DRAIN);

    public static final RecipeKey<List<Ingredient>> TV_INPUT =
        ListRecipeComponent.create(IngredientComponent.INGREDIENT.instance(), false, false).key("input", ComponentRole.INPUT);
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
        IngredientComponent.INGREDIENT.key("tool", ComponentRole.INPUT);
    public static final RecipeKey<List<Ingredient>> AT_INPUTS =
        ListRecipeComponent.create(IngredientComponent.INGREDIENT.instance(), false, false).key("inputs", ComponentRole.INPUT);
    public static final RecipeKey<List<ItemStack>> AT_GUARANTEED_OUTPUTS =
        ListRecipeComponent.create(ItemStackComponent.ITEM_STACK.instance(), false, false).key("guaranteed_outputs", ComponentRole.OUTPUT);

    public static final CustomObjectRecipeComponent AT_CHANCE_ENTRY = RecipeComponent.builder(
        new CustomObjectRecipeComponent.Key("item", ItemStackComponent.ITEM_STACK.instance()),
        new CustomObjectRecipeComponent.Key("chance", NumberComponent.DOUBLE)
    );
    public static final RecipeKey<List<List<CustomObjectRecipeComponent.Value>>> AT_CHANCE_OUTPUTS =
        ListRecipeComponent.create(AT_CHANCE_ENTRY, false, false)
            .key("chance_outputs", ComponentRole.OUTPUT)
            .optional(List.of());

    public static final RecipeSchema ATHANOR_SCHEMA = new RecipeSchema(
        AT_GUARANTEED_OUTPUTS, AT_INPUTS, AT_TOOL, AT_CHANCE_OUTPUTS
    );

    public static final RecipeKey<String> AA_TEXTURE =
        StringComponent.STRING.key("texture", ComponentRole.OTHER);
    public static final RecipeKey<Ingredient> AA_BASE_INPUT =
        IngredientComponent.INGREDIENT.key("baseinput", ComponentRole.INPUT);
    public static final RecipeKey<Ingredient> AA_ADDED_INPUT =
        IngredientComponent.INGREDIENT.key("addedinput", ComponentRole.INPUT);
    public static final RecipeKey<ItemStack> AA_OUTPUT =
        ItemStackComponent.ITEM_STACK.key("output", ComponentRole.OUTPUT).optional(ItemStack.EMPTY);

    public static final RecipeSchema ALCHEMY_ARRAY_SCHEMA = new RecipeSchema(
        AA_TEXTURE, AA_BASE_INPUT, AA_ADDED_INPUT, AA_OUTPUT
    ).constructor(AA_OUTPUT, AA_TEXTURE, AA_BASE_INPUT, AA_ADDED_INPUT);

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

    public static final RecipeSchema ARA_VITAE_SCHEMA = new RecipeSchema(
        AV_INPUT, AV_OUTPUT, AV_MIN_TIER, AV_BLOOD_NEEDED, AV_CRAFT_SPEED, AV_DRAIN_SPEED
    ).constructor(AV_OUTPUT, AV_INPUT, AV_MIN_TIER, AV_BLOOD_NEEDED, AV_CRAFT_SPEED, AV_DRAIN_SPEED);

    @Override
    public void registerRecipeSchemas(RecipeSchemaRegistry event) {
        event.register(id("hellfire_forge"), HELLFIRE_FORGE_SCHEMA);
        event.register(id("alchemytable"), TABULA_VITAE_SCHEMA);
        event.register(id("athanor"), ATHANOR_SCHEMA);
        event.register(id("array"), ALCHEMY_ARRAY_SCHEMA);
        event.register(id("ara_vitae_recipe"), ARA_VITAE_SCHEMA);
    }
}