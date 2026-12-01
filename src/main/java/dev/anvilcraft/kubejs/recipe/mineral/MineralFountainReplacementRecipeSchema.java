package dev.anvilcraft.kubejs.recipe.mineral;

import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public interface MineralFountainReplacementRecipeSchema extends MineralFountainSchemaSupport {
    @SuppressWarnings("unused")
    class MineralFountainReplacementKubeRecipe extends MineralFountainKubeRecipe<MineralFountainReplacementKubeRecipe> {
        public MineralFountainReplacementKubeRecipe replace(ResourceLocation fluidId) {
            this.computeIfAbsent(REPLACE, ArrayList::new).add(fluidId);
            this.save();
            return this;
        }

        public MineralFountainReplacementKubeRecipe chance(double chance) {
            this.setValue(CHANCE, chance);
            this.save();
            return this;
        }
    }

    RecipeKey<List<ResourceLocation>> REPLACE = AnvilCraftRecipeComponents.RESOURCE_LOCATION
        .asList()
        .inputKey("replace")
        .optional(List.of());
    RecipeKey<Double> CHANCE = NumberComponent.DOUBLE
        .otherKey("chance")
        .optional(0.0);

    RecipeSchema SCHEMA = new RecipeSchema(
        DIMENSION,
        HEIGHT,
        REPLACE,
        PRIORITY,
        CHANCE,
        FROM_BLOCK,
        TO_BLOCK,
        HEAT,
        TO_FLUID
    )
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("mineral_fountain_replacement"),
            MineralFountainReplacementKubeRecipe.class,
            MineralFountainReplacementKubeRecipe::new
        ))
        .constructor(REPLACE, FROM_BLOCK, TO_BLOCK, CHANCE)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
