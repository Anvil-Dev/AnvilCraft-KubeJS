package dev.anvilcraft.kubejs.recipe;

import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.FluidStackComponent;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.component.SizedFluidIngredientComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.ArrayList;
import java.util.List;

public interface FluidMixingRecipeSchema {
    @SuppressWarnings("unused")
    class FluidMixingKubeRecipe extends AnvilCraftKubeRecipe {
        public FluidMixingKubeRecipe requires(SizedFluidIngredient ingredient) {
            this.computeIfAbsent(INGREDIENTS, ArrayList::new).add(ingredient);
            this.save();
            return this;
        }

        public FluidMixingKubeRecipe requires(FluidStack fluid) {
            return this.requires(SizedFluidIngredient.of(fluid.getFluid(), fluid.getAmount()));
        }

        public FluidMixingKubeRecipe result(ItemStack stack) {
            this.computeIfAbsent(RESULTS, ArrayList::new).add(stack);
            this.save();
            return this;
        }

        public FluidMixingKubeRecipe fluidResult(FluidStack fluid) {
            this.computeIfAbsent(FLUID_RESULTS, ArrayList::new).add(fluid);
            this.save();
            return this;
        }

        public FluidMixingKubeRecipe consumeMaximum(boolean consumeMaximum) {
            this.setValue(CONSUME_MAXIMUM, consumeMaximum);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<List<SizedFluidIngredient>> INGREDIENTS = SizedFluidIngredientComponent.SIZED_FLUID_INGREDIENT
        .asList()
        .inputKey("ingredients")
        .defaultOptional();
    RecipeKey<List<ItemStack>> RESULTS = ItemStackComponent.ITEM_STACK
        .asList()
        .outputKey("results")
        .optional(List.of());
    RecipeKey<List<FluidStack>> FLUID_RESULTS = FluidStackComponent.FLUID_STACK
        .asList()
        .outputKey("fluid_results")
        .optional(List.of());
    RecipeKey<Boolean> CONSUME_MAXIMUM = BooleanComponent.BOOLEAN
        .otherKey("consume_maximum")
        .optional(false);

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENTS, RESULTS, FLUID_RESULTS, CONSUME_MAXIMUM)
        .factory(new KubeRecipeFactory(AnvilCraft.of("fluid_mixing"), FluidMixingKubeRecipe.class, FluidMixingKubeRecipe::new))
        .constructor(INGREDIENTS, RESULTS, FLUID_RESULTS, CONSUME_MAXIMUM)
        .constructor(INGREDIENTS, RESULTS, FLUID_RESULTS)
        .constructor(INGREDIENTS, FLUID_RESULTS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
