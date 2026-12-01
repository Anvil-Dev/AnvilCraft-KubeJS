package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.recipe.components.ChanceItemStackComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.anvilcraft.lib.v2.util.predicate.ChanceItemStack;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.recipe.anvil.collision.BlockTransform;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.ArrayList;
import java.util.List;

public interface AnvilCollisionCraftRecipeSchema {
    @SuppressWarnings("unused")
    class AnvilCollisionCraftKubeRecipe extends AnvilCraftKubeRecipe {
        public AnvilCollisionCraftKubeRecipe anvil(Block... anvil) {
            this.setValue(ANVIL, BlockStatePredicate.builder().of(anvil).build());
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe anvilTag(String tag) {
            this.setValue(ANVIL, BlockStatePredicate.builder().of(
                BuiltInRegistries.BLOCK,
                TagKeyWrapper.fromString(tag, Registries.BLOCK)
            ).build());
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe consume(boolean consume) {
            this.setValue(CONSUME, consume);
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe hitBlock(Block... blocks) {
            this.setValue(HIT_BLOCK, BlockStatePredicate.builder().of(blocks).build());
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe hitBlockTag(String tag) {
            this.setValue(HIT_BLOCK, BlockStatePredicate.builder().of(
                BuiltInRegistries.BLOCK,
                TagKeyWrapper.fromString(tag, Registries.BLOCK)
            ).build());
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe transformBlock(BlockTransform transform) {
            this.computeIfAbsent(TRANSFORM_BLOCKS, ArrayList::new).add(transform);
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe transformBlock(Block input, Block output, int maxCount) {
            return this.transformBlock(new BlockTransform(
                BlockStatePredicate.builder().of(input).build(),
                new ChanceBlockState(output.defaultBlockState(), 1.0f),
                maxCount
            ));
        }

        public AnvilCollisionCraftKubeRecipe outputItem(ItemStack stack, float chance) {
            this.computeIfAbsent(OUTPUT_ITEMS, ArrayList::new)
                .add(ChanceItemStack.of(
                    toItemStackTemplate(stack),
                    BinomialDistributionGenerator.binomial(stack.getCount(), chance)
                ));
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe outputItem(ItemStack stack) {
            this.computeIfAbsent(OUTPUT_ITEMS, ArrayList::new)
                .add(ChanceItemStack.of(
                    toItemStackTemplate(stack),
                    ConstantValue.exactly(stack.getCount())
                ));
            this.save();
            return this;
        }

        public AnvilCollisionCraftKubeRecipe speed(int speed) {
            this.setValue(SPEED, speed);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<BlockStatePredicate> ANVIL = BlockStatePredicateComponent.INSTANCE
        .inputKey("anvil")
        .defaultOptional();
    RecipeKey<Boolean> CONSUME = BooleanComponent.BOOLEAN
        .otherKey("consume")
        .optional(false);
    RecipeKey<BlockStatePredicate> HIT_BLOCK = BlockStatePredicateComponent.INSTANCE
        .inputKey("hitBlock")
        .defaultOptional();
    RecipeKey<List<BlockTransform>> TRANSFORM_BLOCKS = AnvilCraftRecipeComponents.BLOCK_TRANSFORM
        .asList()
        .outputKey("transform_blocks")
        .optional(List.of());
    RecipeKey<List<ChanceItemStack>> OUTPUT_ITEMS = ChanceItemStackComponent.INSTANCE
        .asList()
        .outputKey("output_items")
        .optional(List.of());
    RecipeKey<Integer> SPEED = NumberComponent.INT
        .otherKey("speed")
        .optional(0);

    RecipeSchema SCHEMA = new RecipeSchema(ANVIL, CONSUME, HIT_BLOCK, TRANSFORM_BLOCKS, OUTPUT_ITEMS, SPEED)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("anvil_collision"),
            AnvilCollisionCraftKubeRecipe.class,
            AnvilCollisionCraftKubeRecipe::new
        ))
        .constructor(ANVIL, CONSUME, HIT_BLOCK, TRANSFORM_BLOCKS, OUTPUT_ITEMS, SPEED)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
