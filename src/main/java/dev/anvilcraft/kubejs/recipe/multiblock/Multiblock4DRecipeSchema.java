package dev.anvilcraft.kubejs.recipe.multiblock;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.lib.v2.multiblock.dynamic.definition.MultiblockDefinition;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public interface Multiblock4DRecipeSchema {
    @SuppressWarnings("unused")
    class Multiblock4DKubeRecipe extends AnvilCraftKubeRecipe {
        public Multiblock4DKubeRecipe definition(MultiblockDefinition definition) {
            this.computeIfAbsent(DEFINITIONS, ArrayList::new).add(definition);
            this.save();
            return this;
        }

        public Multiblock4DKubeRecipe result(ItemStack result) {
            this.setValue(RESULT, result);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<List<MultiblockDefinition>> DEFINITIONS = AnvilCraftRecipeComponents.MULTIBLOCK_DEFINITION
        .asList()
        .inputKey("definitions")
        .defaultOptional();
    RecipeKey<ItemStack> RESULT = ItemStackComponent.ITEM_STACK
        .outputKey("result")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(DEFINITIONS, RESULT)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("4d_multiblock"),
            Multiblock4DKubeRecipe.class,
            Multiblock4DKubeRecipe::new
        ))
        .constructor(DEFINITIONS, RESULT)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
