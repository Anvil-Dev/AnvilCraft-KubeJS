package dev.anvilcraft.kubejs.recipe;

import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public interface EnergyWeaponMakeRecipeSchema {
    @SuppressWarnings("unused")
    class EnergyWeaponMakeKubeRecipe extends AnvilCraftKubeRecipe {
        public EnergyWeaponMakeKubeRecipe requires(ItemStack ingredient) {
            this.computeIfAbsent(INGREDIENTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item().of(toItemStackTemplate(ingredient)).build());
            this.save();
            return this;
        }

        public EnergyWeaponMakeKubeRecipe requiresTag(String tag, int count) {
            this.computeIfAbsent(INGREDIENTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item()
                    .of(BuiltInRegistries.ITEM, TagKeyWrapper.fromString(tag, Registries.ITEM))
                    .withCount(count)
                    .build());
            this.save();
            return this;
        }

        public EnergyWeaponMakeKubeRecipe requiresTag(String tag) {
            return this.requiresTag(tag, 1);
        }

        public EnergyWeaponMakeKubeRecipe result(ItemStack result) {
            this.setValue(RESULT, result);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<List<ItemIngredientPredicate>> INGREDIENTS = ItemIngredientPredicateComponent.INSTANCE
        .asList()
        .inputKey("ingredients")
        .defaultOptional();
    RecipeKey<ItemStack> RESULT = ItemStackComponent.ITEM_STACK
        .outputKey("result")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENTS, RESULT)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("energy_weapon_make"),
            EnergyWeaponMakeKubeRecipe.class,
            EnergyWeaponMakeKubeRecipe::new
        ))
        .constructor(INGREDIENTS, RESULT)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
