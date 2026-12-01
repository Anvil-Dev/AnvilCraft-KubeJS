package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.recipe.components.ChanceBlockStateComponent;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.recipe.anvil.procedural.ProceduralProcessStep;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public interface ProceduralProcessRecipeSchema {
    @SuppressWarnings("unused")
    class ProceduralProcessKubeRecipe extends AnvilCraftKubeRecipe {
        public ProceduralProcessKubeRecipe initialBlock(BlockStatePredicate block) {
            this.setValue(INITIAL_BLOCK, block);
            this.save();
            return this;
        }

        public ProceduralProcessKubeRecipe initialBlock(Block... block) {
            return this.initialBlock(BlockStatePredicate.builder().of(block).build());
        }

        public ProceduralProcessKubeRecipe step(ProceduralProcessStep step) {
            this.computeIfAbsent(STEPS, ArrayList::new).add(step);
            this.save();
            return this;
        }

        public ProceduralProcessKubeRecipe resultBlock(ChanceBlockState resultBlock) {
            this.setValue(RESULT_BLOCK, resultBlock);
            this.save();
            return this;
        }

        public ProceduralProcessKubeRecipe resultBlock(Block resultBlock) {
            return this.resultBlock(new ChanceBlockState(resultBlock.defaultBlockState(), 1.0f));
        }

        public ProceduralProcessKubeRecipe icon(ItemStack icon) {
            this.setValue(ICON, icon);
            this.save();
            return this;
        }

        public ProceduralProcessKubeRecipe loop(int loop) {
            this.setValue(LOOP, loop);
            this.save();
            return this;
        }

        public ProceduralProcessKubeRecipe displayedModel(ResourceLocation model) {
            this.setValue(DISPLAYED_MODEL, model);
            this.save();
            return this;
        }

        public ProceduralProcessKubeRecipe displayedModels(List<ResourceLocation> models) {
            this.setValue(DISPLAYED_MODELS, models);
            this.save();
            return this;
        }

        public ProceduralProcessKubeRecipe multipleLoopFirstStep(ProceduralProcessStep step) {
            this.setValue(MULTIPLE_LOOP_FIRST_STEP, step);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<BlockStatePredicate> INITIAL_BLOCK = BlockStatePredicateComponent.INSTANCE
        .inputKey("initial_block")
        .defaultOptional();
    RecipeKey<List<ProceduralProcessStep>> STEPS = AnvilCraftRecipeComponents.PROCEDURAL_PROCESS_STEP
        .asList()
        .inputKey("steps")
        .defaultOptional();
    RecipeKey<ChanceBlockState> RESULT_BLOCK = ChanceBlockStateComponent.INSTANCE
        .outputKey("result_block")
        .defaultOptional();
    RecipeKey<ItemStack> ICON = ItemStackComponent.OPTIONAL_ITEM_STACK
        .otherKey("icon")
        .defaultOptional();
    RecipeKey<Integer> LOOP = NumberComponent.INT
        .otherKey("loop")
        .optional(1);
    RecipeKey<ResourceLocation> DISPLAYED_MODEL = AnvilCraftRecipeComponents.RESOURCE_LOCATION
        .otherKey("displayed_model")
        .defaultOptional();
    RecipeKey<List<ResourceLocation>> DISPLAYED_MODELS = AnvilCraftRecipeComponents.RESOURCE_LOCATION
        .asList()
        .otherKey("displayed_models")
        .optional(List.of());
    RecipeKey<ProceduralProcessStep> MULTIPLE_LOOP_FIRST_STEP = AnvilCraftRecipeComponents.PROCEDURAL_PROCESS_STEP
        .inputKey("multiple_loop_first_step")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(
        INITIAL_BLOCK,
        STEPS,
        RESULT_BLOCK,
        ICON,
        LOOP,
        DISPLAYED_MODEL,
        DISPLAYED_MODELS,
        MULTIPLE_LOOP_FIRST_STEP
    )
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("procedural_process"),
            ProceduralProcessKubeRecipe.class,
            ProceduralProcessKubeRecipe::new
        ))
        .constructor(INITIAL_BLOCK, STEPS, RESULT_BLOCK, ICON, LOOP)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
