package dev.anvilcraft.kubejs.recipe.multiblock;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.lib.v2.multiblock.dynamic.definition.MultiblockDefinition;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.recipe.multiblock.ModifySpawnerAction;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.BlockPos;

public interface MultiblockConversionRecipeSchema {
    @SuppressWarnings("unused")
    class MultiblockConversionKubeRecipe extends AnvilCraftKubeRecipe {
        public MultiblockConversionKubeRecipe inputPattern(MultiblockDefinition pattern) {
            this.setValue(INPUT_PATTERN, pattern);
            this.save();
            return this;
        }

        public MultiblockConversionKubeRecipe outputPattern(MultiblockDefinition pattern) {
            this.setValue(OUTPUT_PATTERN, pattern);
            this.save();
            return this;
        }

        public MultiblockConversionKubeRecipe modifySpawnerAction(BlockPos fromPos, BlockPos toPos) {
            this.setValue(MODIFY_SPAWNER_ACTION, new ModifySpawnerAction(fromPos, toPos));
            this.save();
            return this;
        }

        public MultiblockConversionKubeRecipe modifySpawnerAction(ModifySpawnerAction action) {
            this.setValue(MODIFY_SPAWNER_ACTION, action);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<MultiblockDefinition> INPUT_PATTERN = AnvilCraftRecipeComponents.MULTIBLOCK_DEFINITION
        .inputKey("inputPattern")
        .defaultOptional();
    RecipeKey<MultiblockDefinition> OUTPUT_PATTERN = AnvilCraftRecipeComponents.MULTIBLOCK_DEFINITION
        .outputKey("outputPattern")
        .defaultOptional();
    RecipeKey<ModifySpawnerAction> MODIFY_SPAWNER_ACTION = AnvilCraftRecipeComponents.MODIFY_SPAWNER_ACTION
        .otherKey("modifySpawnerAction")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(INPUT_PATTERN, OUTPUT_PATTERN, MODIFY_SPAWNER_ACTION)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("multiblock_conversion"),
            MultiblockConversionKubeRecipe.class,
            MultiblockConversionKubeRecipe::new
        ))
        .constructor(INPUT_PATTERN, OUTPUT_PATTERN, MODIFY_SPAWNER_ACTION)
        .constructor(INPUT_PATTERN, OUTPUT_PATTERN)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
