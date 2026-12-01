package dev.anvilcraft.kubejs.recipe.mineral;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.recipe.components.ChanceBlockStateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.dubhe.anvilcraft.api.heat.HeatTier;
import dev.dubhe.anvilcraft.recipe.mineral.AbstractMineralFountainRecipe;
import dev.dubhe.anvilcraft.recipe.mineral.HeightRange;
import dev.dubhe.anvilcraft.recipe.mineral.MineralFountainHeat;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.FluidStackComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.fluids.FluidStack;

public interface MineralFountainSchemaSupport {
    RecipeKey<ResourceLocation> DIMENSION = AnvilCraftRecipeComponents.RESOURCE_LOCATION
        .otherKey("dimension")
        .defaultOptional();
    RecipeKey<HeightRange> HEIGHT = AnvilCraftRecipeComponents.HEIGHT_RANGE
        .otherKey("height")
        .optional(HeightRange.DEFAULT);
    RecipeKey<Integer> PRIORITY = NumberComponent.INT
        .otherKey("priority")
        .optional(0);
    RecipeKey<Integer> WEIGHT = NumberComponent.INT
        .otherKey("weight")
        .optional(AbstractMineralFountainRecipe.DEFAULT_WEIGHT);
    RecipeKey<BlockStatePredicate> FROM_BLOCK = BlockStatePredicateComponent.INSTANCE
        .inputKey("from_block")
        .optional(AbstractMineralFountainRecipe.DEFAULT_FROM);
    RecipeKey<ChanceBlockState> TO_BLOCK = ChanceBlockStateComponent.INSTANCE
        .outputKey("to_block")
        .defaultOptional();
    RecipeKey<MineralFountainHeat> HEAT = AnvilCraftRecipeComponents.MINERAL_FOUNTAIN_HEAT
        .otherKey("heat")
        .defaultOptional();
    RecipeKey<FluidStack> TO_FLUID = FluidStackComponent.FLUID_STACK
        .outputKey("to_fluid")
        .defaultOptional();

    @SuppressWarnings({"unchecked", "unused"})
    abstract class MineralFountainKubeRecipe<T extends MineralFountainKubeRecipe<T>> extends AnvilCraftKubeRecipe {
        protected T self() {
            return (T) this;
        }

        public T dimension(ResourceLocation dimension) {
            this.setValue(DIMENSION, dimension);
            this.save();
            return this.self();
        }

        public T height(int min, int max) {
            this.setValue(HEIGHT, new HeightRange(min, max));
            this.save();
            return this.self();
        }

        public T priority(int priority) {
            this.setValue(PRIORITY, priority);
            this.save();
            return this.self();
        }

        public T fromBlock(Block... block) {
            this.setValue(FROM_BLOCK, BlockStatePredicate.builder().of(block).build());
            this.save();
            return this.self();
        }

        public T fromBlockTag(String tag) {
            this.setValue(FROM_BLOCK, BlockStatePredicate.builder().of(TagKeyWrapper.fromString(tag, Registries.BLOCK)).build());
            this.save();
            return this.self();
        }

        public T toBlock(Block block) {
            this.setValue(TO_BLOCK, new ChanceBlockState(block.defaultBlockState(), 1.0f));
            this.save();
            return this.self();
        }

        public T toBlock(ChanceBlockState state) {
            this.setValue(TO_BLOCK, state);
            this.save();
            return this.self();
        }

        public T heat(HeatTier tier, int duration, int count) {
            this.setValue(HEAT, new MineralFountainHeat(tier, duration, count));
            this.save();
            return this.self();
        }

        public T toFluid(FluidStack fluid) {
            this.setValue(TO_FLUID, fluid);
            this.save();
            return this.self();
        }

        @Override
        protected void validate() {
        }
    }
}
