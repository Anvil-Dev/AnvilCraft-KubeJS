package dev.anvilcraft.kubejs.recipe.transform;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.recipe.transform.NumericTagValuePredicate;
import dev.dubhe.anvilcraft.recipe.transform.TagModification;
import dev.dubhe.anvilcraft.recipe.transform.TransformOptions;
import dev.dubhe.anvilcraft.recipe.transform.TransformResult;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public interface MobTransformWithItemRecipeSchema {
    @SuppressWarnings("unused")
    class MobTransformWithItemKubeRecipe extends AnvilCraftKubeRecipe {
        public MobTransformWithItemKubeRecipe input(EntityType<?> entityType) {
            this.setValue(INPUT, entityType);
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe requires(ItemStack ingredient) {
            this.computeIfAbsent(INGREDIENTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item().of(toItemStackTemplate(ingredient)).build());
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe requiresTag(String tag, int count) {
            this.computeIfAbsent(INGREDIENTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item()
                    .of(BuiltInRegistries.ITEM, TagKeyWrapper.fromString(tag, Registries.ITEM))
                    .withCount(count)
                    .build());
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe requiresTag(String tag) {
            return this.requiresTag(tag, 1);
        }

        public MobTransformWithItemKubeRecipe specialResult(EntityType<?> entityType, double probability) {
            this.setValue(SPECIAL_RESULT, new TransformResult(entityType, probability));
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe specialResult(EntityType<?> entityType) {
            return this.specialResult(entityType, 1.0);
        }

        public MobTransformWithItemKubeRecipe itemResult(ItemStack itemResult) {
            this.setValue(ITEM_RESULT, itemResult);
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe chancePercentPerItem(int chancePercentPerItem) {
            this.setValue(CHANCE_PERCENT_PER_ITEM, chancePercentPerItem);
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe predicate(Consumer<NumericTagValuePredicate.Builder> consumer) {
            var builder = NumericTagValuePredicate.builder();
            consumer.accept(builder);
            this.computeIfAbsent(TAG_PREDICATES, ArrayList::new).add(builder.build());
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe modification(Consumer<TagModification.Builder> consumer) {
            var builder = TagModification.builder();
            consumer.accept(builder);
            this.computeIfAbsent(TAG_MODIFICATIONS, ArrayList::new).add(builder.build());
            this.save();
            return this;
        }

        public MobTransformWithItemKubeRecipe transformOption(TransformOptions transformOptions) {
            this.computeIfAbsent(TRANSFORM_OPTIONS, ArrayList::new).add(transformOptions);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<EntityType<?>> INPUT = AnvilCraftRecipeComponents.ENTITY_TYPE
        .inputKey("input")
        .defaultOptional();
    RecipeKey<List<ItemIngredientPredicate>> INGREDIENTS = ItemIngredientPredicateComponent.INSTANCE
        .asList()
        .inputKey("ingredients")
        .optional(List.of());
    RecipeKey<TransformResult> SPECIAL_RESULT = AnvilCraftRecipeComponents.TRANSFORM_RESULT
        .outputKey("special_result")
        .defaultOptional();
    RecipeKey<ItemStack> ITEM_RESULT = ItemStackComponent.ITEM_STACK
        .outputKey("item_result")
        .defaultOptional();
    RecipeKey<Integer> CHANCE_PERCENT_PER_ITEM = NumberComponent.INT
        .otherKey("chance_percent_per_item")
        .defaultOptional();
    RecipeKey<List<NumericTagValuePredicate>> TAG_PREDICATES = AnvilCraftRecipeComponents.NUMERIC_TAG_VALUE_PREDICATE
        .asList()
        .otherKey("tag_predicates")
        .optional(List.of());
    RecipeKey<List<TagModification>> TAG_MODIFICATIONS = AnvilCraftRecipeComponents.TAG_MODIFICATION
        .asList()
        .outputKey("tag_modifications")
        .optional(List.of());
    RecipeKey<List<TransformOptions>> TRANSFORM_OPTIONS = AnvilCraftRecipeComponents.TRANSFORM_OPTIONS
        .asList()
        .outputKey("transform_options")
        .optional(List.of());

    RecipeSchema SCHEMA = new RecipeSchema(
        INPUT,
        INGREDIENTS,
        SPECIAL_RESULT,
        ITEM_RESULT,
        CHANCE_PERCENT_PER_ITEM,
        TAG_PREDICATES,
        TAG_MODIFICATIONS,
        TRANSFORM_OPTIONS
    )
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("mob_transform_with_item"),
            MobTransformWithItemKubeRecipe.class,
            MobTransformWithItemKubeRecipe::new
        ))
        .constructor(INPUT, INGREDIENTS, SPECIAL_RESULT, ITEM_RESULT, CHANCE_PERCENT_PER_ITEM)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
