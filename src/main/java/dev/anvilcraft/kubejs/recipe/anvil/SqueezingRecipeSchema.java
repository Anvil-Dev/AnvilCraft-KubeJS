package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.recipe.components.ChanceBlockStateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.recipe.anvil.predicate.block.HasAnvil;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ComponentRole;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;

public interface SqueezingRecipeSchema extends CauldronSchemaSupport {
    @SuppressWarnings("unused")
    class SqueezingKubeRecipe extends CauldronKubeRecipe<SqueezingKubeRecipe> {
        public SqueezingKubeRecipe input(Block... block) {
            this.setValue(INGREDIENT, BlockStatePredicate.builder().of(block).build());
            this.save();
            return this;
        }

        public final SqueezingKubeRecipe inputTag(String block) {
            this.setValue(INGREDIENT, BlockStatePredicate.builder().of(
                BuiltInRegistries.BLOCK,
                TagKeyWrapper.fromString(block, Registries.BLOCK)
            ).build());
            this.save();
            return this;
        }

        public SqueezingKubeRecipe result(Block block) {
            this.setValue(RESULT, new ChanceBlockState(block.defaultBlockState(), 1.0f));
            this.save();
            return this;
        }

        public SqueezingKubeRecipe anvil(HasAnvil anvil) {
            this.setValue(ANVIL, anvil);
            this.save();
            return this;
        }
    }

    RecipeKey<BlockStatePredicate> INGREDIENT = BlockStatePredicateComponent.INSTANCE
        .key("ingredient", ComponentRole.INPUT)
        .defaultOptional();
    RecipeKey<ChanceBlockState> RESULT = ChanceBlockStateComponent.INSTANCE
        .key("result", ComponentRole.OUTPUT)
        .defaultOptional();
    RecipeKey<HasAnvil> ANVIL = AnvilCraftRecipeComponents.HAS_ANVIL
        .inputKey("anvil")
        .optional(HasAnvil.DEFAULT);

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENT, RESULT, FLUID, CONSUME, TRANSFORM, CHANCE, IGNITED, ANVIL)
        .factory(new KubeRecipeFactory(AnvilCraft.of("squeezing"), SqueezingKubeRecipe.class, SqueezingKubeRecipe::new))
        .constructor(INGREDIENT, RESULT, FLUID, CONSUME, TRANSFORM, CHANCE, IGNITED, ANVIL)
        .constructor(INGREDIENT, RESULT, FLUID, CONSUME, TRANSFORM)
        .constructor(INGREDIENT, RESULT, FLUID, CONSUME)
        .constructor(INGREDIENT, RESULT, FLUID)
        .constructor(INGREDIENT, RESULT)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
