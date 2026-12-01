package dev.anvilcraft.kubejs.recipe.multiblock;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.multiblock.dynamic.definition.MultiblockDefinition;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public interface MultiblockRecipeSchema {
    @SuppressWarnings("unused")
    class MultiblockKubeRecipe extends AnvilCraftKubeRecipe {
        private final MultiblockDefinition.SeriaBuilder builder = MultiblockDefinition.seriaBuilder();

        public MultiblockKubeRecipe pattern(MultiblockDefinition pattern) {
            this.setValue(PATTERN, pattern);
            this.save();
            return this;
        }

        public MultiblockKubeRecipe layer(String... layers) {
            this.builder.layer(layers);
            return this.buildPattern();
        }

        public MultiblockKubeRecipe symbol(char symbol, BlockStatePredicate predicate) {
            BlockStatePredicate.Builder predicateBuilder = BlockStatePredicate.builder()
                .of(predicate.getBlocks().stream().map(holder -> holder.value()).toList());
            return this.symbol(symbol, predicateBuilder);
        }

        public MultiblockKubeRecipe symbol(char symbol, BlockStatePredicate.Builder predicate) {
            this.builder.map(symbol, predicate);
            return this.buildPattern();
        }

        public MultiblockKubeRecipe symbol(char symbol, Block block) {
            this.builder.map(symbol, block);
            return this.buildPattern();
        }

        public MultiblockKubeRecipe symbol(char symbol, BlockState state) {
            this.builder.map(symbol, state);
            return this.buildPattern();
        }

        public MultiblockKubeRecipe symbolTag(char symbol, String blockTag) {
            return this.symbol(
                symbol,
                BlockStatePredicate.builder().of(
                    BuiltInRegistries.BLOCK,
                    TagKeyWrapper.fromString(blockTag, Registries.BLOCK)
                )
            );
        }

        public MultiblockKubeRecipe result(ItemStack result) {
            this.setValue(RESULT, result);
            this.save();
            return this;
        }

        private MultiblockKubeRecipe buildPattern() {
            this.setValue(PATTERN, this.builder.build());
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<MultiblockDefinition> PATTERN = AnvilCraftRecipeComponents.MULTIBLOCK_DEFINITION
        .inputKey("pattern")
        .defaultOptional();
    RecipeKey<ItemStack> RESULT = ItemStackComponent.ITEM_STACK
        .outputKey("result")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(PATTERN, RESULT)
        .factory(new KubeRecipeFactory(AnvilCraft.of("multiblock"), MultiblockKubeRecipe.class, MultiblockKubeRecipe::new))
        .constructor(PATTERN, RESULT)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
