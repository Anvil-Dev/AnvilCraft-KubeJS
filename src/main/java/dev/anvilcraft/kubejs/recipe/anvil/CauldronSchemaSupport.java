package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.components.ChanceItemStackComponent;
import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.ChanceItemStack;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.dubhe.anvilcraft.recipe.anvil.util.WrapUtils;
import dev.dubhe.anvilcraft.util.FluidStackPredicate;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.ComponentRole;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidStackTemplate;

import java.util.ArrayList;
import java.util.List;

/**
 * 提供物品输入/输出与 {@link dev.dubhe.anvilcraft.recipe.component.HasCauldronSimple} 炼药锅字段的共享配方键与链式辅助方法。
 */
public interface CauldronSchemaSupport {
    FluidStackPredicate EMPTY_FLUID = FluidStackPredicate.builder().amount(0).build();

    RecipeKey<List<ItemIngredientPredicate>> INGREDIENTS = ItemIngredientPredicateComponent.INSTANCE
        .asList()
        .key("ingredients", ComponentRole.INPUT)
        .optional(List.of())
        .alwaysWrite();
    RecipeKey<List<ChanceItemStack>> RESULTS = ChanceItemStackComponent.INSTANCE
        .asList()
        .key("results", ComponentRole.OUTPUT)
        .optional(List.of())
        .alwaysWrite();

    RecipeKey<FluidStackPredicate> FLUID = AnvilCraftRecipeComponents.FLUID_STACK_PREDICATE
        .inputKey("fluid")
        .optional(EMPTY_FLUID)
        .alwaysWrite();
    RecipeKey<Integer> CONSUME = NumberComponent.INT
        .otherKey("consume")
        .optional(0)
        .alwaysWrite();
    RecipeKey<List<FluidStackTemplate>> TRANSFORM = AnvilCraftRecipeComponents.CAULDRON_TRANSFORMS
        .outputKey("transform")
        .optional(List.of())
        .alwaysWrite();
    RecipeKey<Float> CHANCE = NumberComponent.FLOAT
        .otherKey("chance")
        .optional(1.0f)
        .alwaysWrite();
    RecipeKey<Boolean> IGNITED = BooleanComponent.BOOLEAN
        .otherKey("ignited")
        .optional(false)
        .alwaysWrite();

    @SuppressWarnings({"unchecked", "unused"})
    abstract class CauldronKubeRecipe<T extends CauldronKubeRecipe<T>> extends AnvilCraftKubeRecipe {
        protected T self() {
            return (T) this;
        }

        public T fluid(FluidStackPredicate predicate) {
            this.setValue(FLUID, predicate);
            this.save();
            return this.self();
        }

        public T fluid(Fluid fluid) {
            return this.fluid(FluidStackPredicate.builder().fluid(fluid).build());
        }

        public T fluid(Identifier fluidId) {
            return this.fluid(BuiltInRegistries.FLUID.getValue(fluidId));
        }

        public T fluidTag(String fluidTag) {
            TagKey<Fluid> tag = TagKeyWrapper.fromString(fluidTag, Registries.FLUID);
            return this.fluid(FluidStackPredicate.builder().fluid(tag).build());
        }

        public T cauldron(Block cauldron) {
            return this.fluid(WrapUtils.cauldron2Fluid(cauldron));
        }

        public T emptyCauldron() {
            return this.fluid(EMPTY_FLUID);
        }

        public T consume(int consume) {
            this.setValue(CONSUME, consume);
            this.save();
            return this.self();
        }

        public T transform(FluidStackTemplate fluidStack) {
            this.computeIfAbsent(TRANSFORM, ArrayList::new).add(fluidStack);
            this.save();
            return this.self();
        }

        public T transform(FluidStack fluidStack) {
            if (!fluidStack.isEmpty()) {
                this.transform(FluidStackTemplate.fromNonEmptyStack(fluidStack));
            }
            return this.self();
        }

        public T transform(Fluid fluid, int amount) {
            return this.transform(new FluidStackTemplate(fluid, amount));
        }

        public T transform(Identifier fluidId, int amount) {
            return this.transform(BuiltInRegistries.FLUID.getValue(fluidId), amount);
        }

        public T transform(Block cauldron, int amount) {
            return this.transform(WrapUtils.cauldron2Fluid(cauldron), amount);
        }

        public T chance(float chance) {
            this.setValue(CHANCE, chance);
            this.save();
            return this.self();
        }

        public T ignite() {
            return this.ignited(true);
        }

        public T ignited(boolean ignited) {
            this.setValue(IGNITED, ignited);
            this.save();
            return this.self();
        }

        @Override
        protected void validate() {
        }
    }

    @SuppressWarnings("unused")
    abstract class ItemCauldronKubeRecipe<T extends ItemCauldronKubeRecipe<T>> extends CauldronKubeRecipe<T> {
        public T requiresTag(String ingredient, int count) {
            this.computeIfAbsent(INGREDIENTS, ArrayList::new)
                .add(ItemIngredientPredicate.of(BuiltInRegistries.ITEM, TagKeyWrapper.fromString(ingredient, Registries.ITEM))
                    .withCount(count)
                    .build());
            this.save();
            return this.self();
        }

        public T requiresTag(String ingredient) {
            return this.requiresTag(ingredient, 1);
        }

        public T requires(ItemStack ingredient) {
            this.computeIfAbsent(INGREDIENTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item().of(toItemStackTemplate(ingredient)).build());
            this.save();
            return this.self();
        }

        public T result(ItemStack result, NumberProvider count) {
            this.computeIfAbsent(RESULTS, ArrayList::new)
                .add(ChanceItemStack.of(toItemStackTemplate(result), count));
            this.save();
            return this.self();
        }

        public T result(ItemStack result, float chance) {
            return this.result(result, BinomialDistributionGenerator.binomial(result.getCount(), chance));
        }

        public T result(ItemStack result) {
            return this.result(result, ConstantValue.exactly(result.getCount()));
        }
    }
}
