package dev.anvilcraft.kubejs.recipe;

import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.recipe.components.ChanceBlockStateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.portal.PortalType;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public interface PortalConversionRecipeSchema {
    @SuppressWarnings("unused")
    class PortalConversionKubeRecipe extends AnvilCraftKubeRecipe {
        public PortalConversionKubeRecipe portal(ResourceLocation portalId) {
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
            this.setValue(INPUT, BlockStatePredicate.builder().of(TagKeyWrapper.fromString(tag, Registries.BLOCK)).build());
            this.save();
            return this;
        }

        public PortalConversionKubeRecipe result(Block block) {
            this.setValue(RESULT, new ChanceBlockState(block.defaultBlockState(), 1.0f));
            this.save();
            return this;
        }

        public PortalConversionKubeRecipe result(ChanceBlockState result) {
            this.setValue(RESULT, result);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<ResourceLocation> PORTAL = AnvilCraftRecipeComponents.RESOURCE_LOCATION
        .otherKey("portal")
        .defaultOptional();
    RecipeKey<BlockStatePredicate> INPUT = BlockStatePredicateComponent.INSTANCE
        .inputKey("input")
        .defaultOptional();
    RecipeKey<ChanceBlockState> RESULT = ChanceBlockStateComponent.INSTANCE
        .outputKey("result")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(PORTAL, INPUT, RESULT)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("portal_conversion"),
            PortalConversionKubeRecipe.class,
            PortalConversionKubeRecipe::new
        ))
        .constructor(PORTAL, INPUT, RESULT)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
