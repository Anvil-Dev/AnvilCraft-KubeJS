package dev.anvilcraft.kubejs.recipe.celestial;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.block.entity.celestial.PlanetResourceRecipe;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;

public interface PlanetResourceRecipeSchema {
    @SuppressWarnings("unused")
    class PlanetResourceKubeRecipe extends AnvilCraftKubeRecipe {
        public PlanetResourceKubeRecipe category(PlanetResourceRecipe.Category category) {
            this.setValue(CATEGORY, category);
            this.save();
            return this;
        }

        public PlanetResourceKubeRecipe mineral(PlanetResourceRecipe.MineralData mineral) {
            this.setValue(MINERAL, mineral);
            this.save();
            return this;
        }

        public PlanetResourceKubeRecipe fluid(PlanetResourceRecipe.FluidData fluid) {
            this.setValue(FLUID, fluid);
            this.save();
            return this;
        }

        public PlanetResourceKubeRecipe giant(PlanetResourceRecipe.GiantData giant) {
            this.setValue(GIANT, giant);
            this.save();
            return this;
        }

        public PlanetResourceKubeRecipe biological(PlanetResourceRecipe.BiologicalData biological) {
            this.setValue(BIOLOGICAL, biological);
            this.save();
            return this;
        }

        public PlanetResourceKubeRecipe offering(PlanetResourceRecipe.OfferingData offering) {
            this.setValue(OFFERING, offering);
            this.save();
            return this;
        }

        public PlanetResourceKubeRecipe wasteland(PlanetResourceRecipe.WastelandData wasteland) {
            this.setValue(WASTELAND, wasteland);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<PlanetResourceRecipe.Category> CATEGORY = AnvilCraftRecipeComponents.PLANET_RESOURCE_CATEGORY
        .otherKey("category")
        .defaultOptional();
    RecipeKey<PlanetResourceRecipe.MineralData> MINERAL = AnvilCraftRecipeComponents.PLANET_MINERAL_DATA
        .otherKey("mineral")
        .defaultOptional();
    RecipeKey<PlanetResourceRecipe.FluidData> FLUID = AnvilCraftRecipeComponents.PLANET_FLUID_DATA
        .otherKey("fluid")
        .defaultOptional();
    RecipeKey<PlanetResourceRecipe.GiantData> GIANT = AnvilCraftRecipeComponents.PLANET_GIANT_DATA
        .otherKey("giant")
        .defaultOptional();
    RecipeKey<PlanetResourceRecipe.BiologicalData> BIOLOGICAL = AnvilCraftRecipeComponents.PLANET_BIOLOGICAL_DATA
        .otherKey("biological")
        .defaultOptional();
    RecipeKey<PlanetResourceRecipe.OfferingData> OFFERING = AnvilCraftRecipeComponents.PLANET_OFFERING_DATA
        .otherKey("offering")
        .defaultOptional();
    RecipeKey<PlanetResourceRecipe.WastelandData> WASTELAND = AnvilCraftRecipeComponents.PLANET_WASTELAND_DATA
        .otherKey("wasteland")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(CATEGORY, MINERAL, FLUID, GIANT, BIOLOGICAL, OFFERING, WASTELAND)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("planet_resource"),
            PlanetResourceKubeRecipe.class,
            PlanetResourceKubeRecipe::new
        ))
        .constructor(CATEGORY)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
