package dev.anvilcraft.kubejs.recipe.celestial;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.block.entity.celestial.TempleDemandRecipe;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;

import java.util.ArrayList;
import java.util.List;

public interface TempleDemandRecipeSchema {
    @SuppressWarnings("unused")
    class TempleDemandKubeRecipe extends AnvilCraftKubeRecipe {
        public TempleDemandKubeRecipe category(TempleDemandRecipe.Category category) {
            this.setValue(CATEGORY, category);
            this.save();
            return this;
        }

        public TempleDemandKubeRecipe entry(String itemId, int count) {
            this.computeIfAbsent(ENTRIES, ArrayList::new).add(new TempleDemandRecipe.Entry(itemId, count));
            this.save();
            return this;
        }

        public TempleDemandKubeRecipe entry(TempleDemandRecipe.Entry entry) {
            this.computeIfAbsent(ENTRIES, ArrayList::new).add(entry);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<TempleDemandRecipe.Category> CATEGORY = AnvilCraftRecipeComponents.TEMPLE_DEMAND_CATEGORY
        .otherKey("category")
        .defaultOptional();
    RecipeKey<List<TempleDemandRecipe.Entry>> ENTRIES = AnvilCraftRecipeComponents.TEMPLE_DEMAND_ENTRY
        .asList()
        .otherKey("entries")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(CATEGORY, ENTRIES)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("temple_demand"),
            TempleDemandKubeRecipe.class,
            TempleDemandKubeRecipe::new
        ))
        .constructor(CATEGORY, ENTRIES)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
