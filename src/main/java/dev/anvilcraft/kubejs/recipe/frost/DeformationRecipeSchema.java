package dev.anvilcraft.kubejs.recipe.frost;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.recipe.result.RecipeResult;
import dev.dubhe.anvilcraft.recipe.frost.DeformationRecipe;
import dev.dubhe.anvilcraft.recipe.frost.IFrostMaterialPredicate;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public interface DeformationRecipeSchema {
    @SuppressWarnings("unused")
    class DeformationKubeRecipe extends AnvilCraftKubeRecipe {
        public DeformationKubeRecipe template(ItemLike template) {
            this.setValue(TEMPLATE, ItemIngredientPredicate.Builder.item().of(template).build());
            this.save();
            return this;
        }

        public DeformationKubeRecipe material(IFrostMaterialPredicate material) {
            this.setValue(MATERIAL, material);
            this.save();
            return this;
        }

        public DeformationKubeRecipe input(RecipeResult result) {
            this.computeIfAbsent(INPUTS, ArrayList::new).add(result);
            this.save();
            return this;
        }

        public DeformationKubeRecipe input(ItemLike item) {
            return this.input(RecipeResult.simple(item).build());
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<ItemIngredientPredicate> TEMPLATE = ItemIngredientPredicateComponent.INSTANCE
        .inputKey("template")
        .optional(DeformationRecipe.DEFAULT_TEMPLATE);
    RecipeKey<IFrostMaterialPredicate> MATERIAL = AnvilCraftRecipeComponents.FROST_MATERIAL_PREDICATE
        .inputKey("material")
        .defaultOptional();
    RecipeKey<List<RecipeResult>> INPUTS = AnvilCraftRecipeComponents.RECIPE_RESULT_LIST
        .inputKey("inputs")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(TEMPLATE, MATERIAL, INPUTS)
        .factory(new KubeRecipeFactory(AnvilCraft.of("deformation"), DeformationKubeRecipe.class, DeformationKubeRecipe::new))
        .constructor(TEMPLATE, MATERIAL, INPUTS)
        .constructor(MATERIAL, INPUTS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
