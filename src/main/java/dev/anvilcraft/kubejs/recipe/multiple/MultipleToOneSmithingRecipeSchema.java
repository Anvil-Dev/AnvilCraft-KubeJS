package dev.anvilcraft.kubejs.recipe.multiple;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.recipe.result.modifier.IResultModifier;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public interface MultipleToOneSmithingRecipeSchema {
    @SuppressWarnings("unused")
    class MultipleToOneSmithingKubeRecipe extends AnvilCraftKubeRecipe {
        public MultipleToOneSmithingKubeRecipe template(ItemLike template) {
            this.setValue(TEMPLATE, ItemIngredientPredicate.Builder.item().of(template).build());
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe template(ItemIngredientPredicate template) {
            this.setValue(TEMPLATE, template);
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe material(ItemLike material) {
            this.setValue(MATERIAL, ItemIngredientPredicate.Builder.item().of(material).build());
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe materialTag(String tag) {
            this.setValue(
                MATERIAL,
                ItemIngredientPredicate.Builder.item()
                    .of(BuiltInRegistries.ITEM, TagKeyWrapper.fromString(tag, Registries.ITEM))
                    .build()
            );
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe material(ItemIngredientPredicate material) {
            this.setValue(MATERIAL, material);
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe input(ItemStack input) {
            this.computeIfAbsent(INPUTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item().of(toItemStackTemplate(input)).build());
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe inputTag(String tag) {
            this.computeIfAbsent(INPUTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item()
                    .of(BuiltInRegistries.ITEM, TagKeyWrapper.fromString(tag, Registries.ITEM))
                    .build());
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe result(ItemStack result) {
            this.setValue(RESULT, result.getItem());
            this.save();
            return this;
        }

        public MultipleToOneSmithingKubeRecipe modifier(IResultModifier modifier) {
            this.computeIfAbsent(MODIFIERS, ArrayList::new).add(modifier);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<ItemIngredientPredicate> TEMPLATE = ItemIngredientPredicateComponent.INSTANCE
        .inputKey("template")
        .defaultOptional();
    RecipeKey<ItemIngredientPredicate> MATERIAL = ItemIngredientPredicateComponent.INSTANCE
        .inputKey("material")
        .defaultOptional();
    RecipeKey<List<ItemIngredientPredicate>> INPUTS = ItemIngredientPredicateComponent.INSTANCE
        .asList()
        .inputKey("inputs")
        .defaultOptional();
    RecipeKey<Item> RESULT = AnvilCraftRecipeComponents.ITEM
        .outputKey("result")
        .defaultOptional();
    RecipeKey<List<IResultModifier>> MODIFIERS = AnvilCraftRecipeComponents.RESULT_MODIFIER
        .asList()
        .otherKey("modifiers")
        .optional(List.of());

    RecipeSchema SCHEMA = new RecipeSchema(TEMPLATE, MATERIAL, INPUTS, RESULT, MODIFIERS)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("multiple_to_one_smithing"),
            MultipleToOneSmithingKubeRecipe.class,
            MultipleToOneSmithingKubeRecipe::new
        ))
        .constructor(TEMPLATE, MATERIAL, INPUTS, RESULT, MODIFIERS)
        .constructor(TEMPLATE, MATERIAL, INPUTS, RESULT)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
