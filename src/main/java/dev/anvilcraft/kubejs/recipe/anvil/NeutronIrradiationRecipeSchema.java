package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;

public interface NeutronIrradiationRecipeSchema extends CauldronSchemaSupport {
    class NeutronIrradiationKubeRecipe extends ItemCauldronKubeRecipe<NeutronIrradiationKubeRecipe> {
    }

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM, CHANCE, IGNITED)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("neutron_irradiation"),
            NeutronIrradiationKubeRecipe.class,
            NeutronIrradiationKubeRecipe::new
        ))
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM, CHANCE, IGNITED)
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM)
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME)
        .constructor(INGREDIENTS, RESULTS, FLUID)
        .constructor(INGREDIENTS, RESULTS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
