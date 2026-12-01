package dev.anvilcraft.kubejs.recipe.celestial;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialTravelData;
import dev.dubhe.anvilcraft.block.entity.celestial.LiquidCoverage;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.component.StringComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ColorRGBA;

import java.util.ArrayList;
import java.util.List;

public interface SpecialCelestialBodyRecipeSchema {
    @SuppressWarnings("unused")
    class SpecialCelestialBodyKubeRecipe extends AnvilCraftKubeRecipe {
        public SpecialCelestialBodyKubeRecipe name(String name) {
            this.setValue(NAME, name);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe stats(int time, int space, int mass, int energy) {
            this.setValue(TIME, time);
            this.setValue(SPACE, space);
            this.setValue(MASS, mass);
            this.setValue(ENERGY, energy);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe model(String model) {
            this.setValue(MODEL, model);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe atmosphere(int rgb) {
            this.setValue(ATMOSPHERE, new ColorRGBA(rgb));
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe liquidCoverage(LiquidCoverage liquidCoverage) {
            this.setValue(LIQUID_COVERAGE, liquidCoverage);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe magneticField(int magneticField) {
            this.setValue(MAGNETIC_FIELD, magneticField);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe rotationSpeed(int rotationSpeed) {
            this.setValue(ROTATION_SPEED, rotationSpeed);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe axialTilt(float axialTilt) {
            this.setValue(AXIAL_TILT, axialTilt);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe seedItem(ResourceLocation seedItem) {
            this.computeIfAbsent(SEED_ITEMS, ArrayList::new).add(seedItem);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe needsCustomModel(boolean needsCustomModel) {
            this.setValue(NEEDS_CUSTOM_MODEL, needsCustomModel);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe canBeShattered(boolean canBeShattered) {
            this.setValue(CAN_BE_SHATTERED, canBeShattered);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe excludeFromMonolith(boolean excludeFromMonolith) {
            this.setValue(EXCLUDE_FROM_MONOLITH, excludeFromMonolith);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe resources(SpecialCelestialResources resources) {
            this.setValue(RESOURCES, resources);
            this.save();
            return this;
        }

        public SpecialCelestialBodyKubeRecipe landing(CelestialTravelData landing) {
            this.setValue(LANDING, landing);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<String> NAME = StringComponent.STRING.otherKey("name").defaultOptional();
    RecipeKey<Integer> TIME = NumberComponent.INT.otherKey("time").defaultOptional();
    RecipeKey<Integer> SPACE = NumberComponent.INT.otherKey("space").defaultOptional();
    RecipeKey<Integer> MASS = NumberComponent.INT.otherKey("mass").defaultOptional();
    RecipeKey<Integer> ENERGY = NumberComponent.INT.otherKey("energy").defaultOptional();
    RecipeKey<String> MODEL = StringComponent.STRING.otherKey("model").defaultOptional();
    RecipeKey<ColorRGBA> ATMOSPHERE = AnvilCraftRecipeComponents.COLOR_RGBA.otherKey("atmosphere").defaultOptional();
    RecipeKey<LiquidCoverage> LIQUID_COVERAGE = AnvilCraftRecipeComponents.LIQUID_COVERAGE
        .otherKey("liquid_coverage")
        .defaultOptional();
    RecipeKey<Integer> MAGNETIC_FIELD = NumberComponent.INT.otherKey("magnetic_field").defaultOptional();
    RecipeKey<Integer> ROTATION_SPEED = NumberComponent.INT.otherKey("rotation_speed").defaultOptional();
    RecipeKey<Float> AXIAL_TILT = NumberComponent.FLOAT.otherKey("axial_tilt").defaultOptional();
    RecipeKey<List<ResourceLocation>> SEED_ITEMS = AnvilCraftRecipeComponents.RESOURCE_LOCATION
        .asList()
        .inputKey("seed_items")
        .defaultOptional();
    RecipeKey<Boolean> NEEDS_CUSTOM_MODEL = BooleanComponent.BOOLEAN
        .otherKey("needs_custom_model")
        .optional(false);
    RecipeKey<Boolean> CAN_BE_SHATTERED = BooleanComponent.BOOLEAN
        .otherKey("can_be_shattered")
        .defaultOptional();
    RecipeKey<Boolean> EXCLUDE_FROM_MONOLITH = BooleanComponent.BOOLEAN
        .otherKey("exclude_from_monolith")
        .optional(false);
    RecipeKey<SpecialCelestialResources> RESOURCES = AnvilCraftRecipeComponents.SPECIAL_CELESTIAL_RESOURCES
        .otherKey("resources")
        .defaultOptional();
    RecipeKey<CelestialTravelData> LANDING = AnvilCraftRecipeComponents.CELESTIAL_TRAVEL_DATA
        .otherKey("landing")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(
        NAME,
        TIME,
        SPACE,
        MASS,
        ENERGY,
        MODEL,
        ATMOSPHERE,
        LIQUID_COVERAGE,
        MAGNETIC_FIELD,
        ROTATION_SPEED,
        AXIAL_TILT,
        SEED_ITEMS,
        NEEDS_CUSTOM_MODEL,
        CAN_BE_SHATTERED,
        EXCLUDE_FROM_MONOLITH,
        RESOURCES,
        LANDING
    )
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("special_celestial_body"),
            SpecialCelestialBodyKubeRecipe.class,
            SpecialCelestialBodyKubeRecipe::new
        ))
        .constructor(NAME, TIME, SPACE, MASS, ENERGY, MODEL)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
