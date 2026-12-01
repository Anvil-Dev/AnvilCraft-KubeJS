package dev.anvilcraft.kubejs.recipe;

import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.recipe.LaserHitRecipe;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.BlockStateComponent;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public interface LaserHitRecipeSchema {
    @SuppressWarnings("unused")
    class LaserHitKubeRecipe extends AnvilCraftKubeRecipe {
        public LaserHitKubeRecipe input(Block... block) {
            this.setValue(INPUT, BlockStatePredicate.builder().of(block).build());
            this.save();
            return this;
        }

        public LaserHitKubeRecipe inputTag(String tag) {
            this.setValue(INPUT, BlockStatePredicate.builder().of(
                BuiltInRegistries.BLOCK,
                TagKeyWrapper.fromString(tag, Registries.BLOCK)
            ).build());
            this.save();
            return this;
        }

        public LaserHitKubeRecipe dimension(Identifier dimension) {
            this.setValue(DIMENSION, dimension);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe laserStrength(int laserStrength) {
            this.setValue(LASER_STRENGTH, laserStrength);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe hitTime(int hitTime) {
            this.setValue(HIT_TIME, hitTime);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe resultItem(ItemStack stack) {
            this.computeIfAbsent(RESULT_ITEMS, ArrayList::new).add(stack);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe resultBlock(BlockState state) {
            this.setValue(RESULT_BLOCK, state);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe resultBlock(Block block) {
            return this.resultBlock(block.defaultBlockState());
        }

        public LaserHitKubeRecipe useBlockLoot(boolean useBlockLoot) {
            this.setValue(USE_BLOCK_LOOT, useBlockLoot);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe requiresLens(boolean requiresLens) {
            this.setValue(REQUIRES_LENS, requiresLens);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe priority(int priority) {
            this.setValue(PRIORITY, priority);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe laserType(LaserHitRecipe.LaserType laserType) {
            this.setValue(LASER_TYPE, laserType);
            this.save();
            return this;
        }

        public LaserHitKubeRecipe heatDuration(int heatDuration) {
            this.setValue(HEAT_DURATION, heatDuration);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<BlockStatePredicate> INPUT = BlockStatePredicateComponent.INSTANCE
        .inputKey("input")
        .defaultOptional();
    RecipeKey<Identifier> DIMENSION = AnvilCraftRecipeComponents.IDENTIFIER
        .otherKey("dimension")
        .defaultOptional();
    RecipeKey<Integer> LASER_STRENGTH = NumberComponent.INT
        .otherKey("laser_strength")
        .optional(1);
    RecipeKey<Integer> HIT_TIME = NumberComponent.INT
        .otherKey("hit_time")
        .optional(1);
    RecipeKey<List<ItemStack>> RESULT_ITEMS = ItemStackComponent.ITEM_STACK
        .asList()
        .outputKey("result_items")
        .optional(List.of());
    RecipeKey<BlockState> RESULT_BLOCK = BlockStateComponent.BLOCK_STATE
        .outputKey("result_block")
        .optional(Blocks.AIR.defaultBlockState());
    RecipeKey<Boolean> USE_BLOCK_LOOT = BooleanComponent.BOOLEAN
        .otherKey("use_block_loot")
        .optional(false);
    RecipeKey<Boolean> REQUIRES_LENS = BooleanComponent.BOOLEAN
        .otherKey("requires_lens")
        .optional(false);
    RecipeKey<Integer> PRIORITY = NumberComponent.INT
        .otherKey("priority")
        .optional(0);
    RecipeKey<LaserHitRecipe.LaserType> LASER_TYPE = AnvilCraftRecipeComponents.LASER_TYPE
        .otherKey("laser_type")
        .optional(LaserHitRecipe.LaserType.NORMAL);
    RecipeKey<Integer> HEAT_DURATION = NumberComponent.INT
        .otherKey("heat_duration")
        .optional(0);

    RecipeSchema SCHEMA = new RecipeSchema(
        INPUT,
        DIMENSION,
        LASER_STRENGTH,
        HIT_TIME,
        RESULT_ITEMS,
        RESULT_BLOCK,
        USE_BLOCK_LOOT,
        REQUIRES_LENS,
        PRIORITY,
        LASER_TYPE,
        HEAT_DURATION
    )
        .factory(new KubeRecipeFactory(AnvilCraft.of("laser_hit"), LaserHitKubeRecipe.class, LaserHitKubeRecipe::new))
        .constructor(INPUT, LASER_STRENGTH, HIT_TIME, RESULT_ITEMS, RESULT_BLOCK)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
