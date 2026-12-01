package dev.anvilcraft.kubejs.recipe.mineral;

import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.recipe.mineral.AroundRequirement;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public interface MineralFountainActiveRecipeSchema extends MineralFountainSchemaSupport {
    @SuppressWarnings("unused")
    class MineralFountainActiveKubeRecipe extends MineralFountainKubeRecipe<MineralFountainActiveKubeRecipe> {
        public MineralFountainActiveKubeRecipe weight(int weight) {
            this.setValue(WEIGHT, weight);
            this.save();
            return this;
        }

        public MineralFountainActiveKubeRecipe around(Block block, int count) {
            this.computeIfAbsent(AROUND, ArrayList::new)
                .add(new AroundRequirement(BlockStatePredicate.builder().of(block).build(), count));
            this.save();
            return this;
        }

        public MineralFountainActiveKubeRecipe around(AroundRequirement requirement) {
            this.computeIfAbsent(AROUND, ArrayList::new).add(requirement);
            this.save();
            return this;
        }
    }

    RecipeKey<List<AroundRequirement>> AROUND = AnvilCraftRecipeComponents.AROUND_REQUIREMENT
        .asList()
        .inputKey("around")
        .optional(List.of());

    RecipeSchema SCHEMA = new RecipeSchema(
        DIMENSION,
        HEIGHT,
        PRIORITY,
        WEIGHT,
        AROUND,
        FROM_BLOCK,
        TO_BLOCK,
        HEAT,
        TO_FLUID
    )
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("mineral_fountain_active"),
            MineralFountainActiveKubeRecipe.class,
            MineralFountainActiveKubeRecipe::new
        ))
        .constructor(FROM_BLOCK, TO_BLOCK, AROUND)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
