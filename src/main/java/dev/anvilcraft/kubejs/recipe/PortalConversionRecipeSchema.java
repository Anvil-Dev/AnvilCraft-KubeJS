package dev.anvilcraft.kubejs.recipe;

import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.anvilcraft.lib.v2.util.predicate.WeightedChanceBlockStates;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.portal.PortalType;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public interface PortalConversionRecipeSchema {
    @SuppressWarnings("unused")
    class PortalConversionKubeRecipe extends AnvilCraftKubeRecipe {
        public PortalConversionKubeRecipe portal(Identifier portalId) {
            this.setValue(PORTAL, portalId);
            this.save();
            return this;
        }

        public PortalConversionKubeRecipe portal(PortalType portalType) {
            return this.portal(portalType.getId());
        }

        public PortalConversionKubeRecipe input(Block... block) {
            this.setValue(INPUT, BlockStatePredicate.builder().of(block).build());
            this.save();
            return this;
        }

        public PortalConversionKubeRecipe inputTag(String tag) {
            this.setValue(INPUT, BlockStatePredicate.builder().of(
                BuiltInRegistries.BLOCK,
                TagKeyWrapper.fromString(tag, Registries.BLOCK)
            ).build());
            this.save();
            return this;
        }

        public PortalConversionKubeRecipe result(Block block) {
            this.setValue(RESULTS, WeightedChanceBlockStates.builder().add(new ChanceBlockState(block.defaultBlockState(), 1.0f)).build());
            this.save();
            return this;
        }

        public PortalConversionKubeRecipe results(WeightedChanceBlockStates results) {
            this.setValue(RESULTS, results);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<Identifier> PORTAL = AnvilCraftRecipeComponents.IDENTIFIER
        .otherKey("portal")
        .defaultOptional();
    RecipeKey<BlockStatePredicate> INPUT = BlockStatePredicateComponent.INSTANCE
        .inputKey("input")
        .defaultOptional();
    RecipeKey<WeightedChanceBlockStates> RESULTS = AnvilCraftRecipeComponents.WEIGHTED_CHANCE_BLOCK_STATES
        .outputKey("results")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(PORTAL, INPUT, RESULTS)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("portal_conversion"),
            PortalConversionKubeRecipe.class,
            PortalConversionKubeRecipe::new
        ))
        .constructor(PORTAL, INPUT, RESULTS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
