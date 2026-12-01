package dev.anvilcraft.kubejs.recipe.frost;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.recipe.result.RecipeResult;
import dev.dubhe.anvilcraft.recipe.frost.FrostSmithingOption;
import dev.dubhe.anvilcraft.recipe.frost.IFrostMaterialPredicate;
import dev.dubhe.anvilcraft.recipe.frost.PermutationRecipe;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public interface PermutationRecipeSchema {
    @SuppressWarnings("unused")
    class PermutationKubeRecipe extends AnvilCraftKubeRecipe {
        public PermutationKubeRecipe template(ItemLike template) {
            this.setValue(TEMPLATE, ItemIngredientPredicate.Builder.item().of(template).build());
            this.save();
            return this;
        }

        public PermutationKubeRecipe input(ItemStack input) {
            this.setValue(INPUT, ItemIngredientPredicate.Builder.item().of(toItemStackTemplate(input)).build());
            this.save();
            return this;
        }

        public PermutationKubeRecipe inputTag(String tag) {
            this.setValue(INPUT, ItemIngredientPredicate.Builder.item()
                .of(BuiltInRegistries.ITEM, TagKeyWrapper.fromString(tag, Registries.ITEM))
                .build());
            this.save();
            return this;
        }

        public PermutationKubeRecipe option(FrostSmithingOption option) {
            this.computeIfAbsent(OPTIONS, ArrayList::new).add(option);
            this.save();
            return this;
        }

        public PermutationKubeRecipe option(IFrostMaterialPredicate material, ItemLike result) {
            return this.option(new FrostSmithingOption(material, RecipeResult.simple(result).build()));
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<ItemIngredientPredicate> TEMPLATE = ItemIngredientPredicateComponent.INSTANCE
        .inputKey("template")
        .optional(PermutationRecipe.DEFAULT_TEMPLATE);
    RecipeKey<ItemIngredientPredicate> INPUT = ItemIngredientPredicateComponent.INSTANCE
        .inputKey("input")
        .defaultOptional();
    RecipeKey<List<FrostSmithingOption>> OPTIONS = AnvilCraftRecipeComponents.FROST_SMITHING_OPTION
        .asList()
        .outputKey("options")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(TEMPLATE, INPUT, OPTIONS)
        .factory(new KubeRecipeFactory(AnvilCraft.of("permutation"), PermutationKubeRecipe.class, PermutationKubeRecipe::new))
        .constructor(TEMPLATE, INPUT, OPTIONS)
        .constructor(INPUT, OPTIONS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
