package dev.anvilcraft.kubejs.recipe.components;

import com.mojang.serialization.Codec;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;

public record IngredientListComponent() implements RecipeComponent<List<Ingredient>> {
    public static final IngredientListComponent INSTANCE = new IngredientListComponent();
    public static final Codec<List<Ingredient>> CONTENT_CODEC = Ingredient.CODEC.listOf();
    public static final ResourceKey<RecipeComponentType<?>> TYPE = RecipeComponentType.key(
        AnvilCraft.of("ingredient_list")
    );

    @Override
    public ResourceKey<RecipeComponentType<?>> type() {
        return TYPE;
    }

    @Override
    public Codec<List<Ingredient>> codec() {
        return IngredientListComponent.CONTENT_CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(List.class);
    }

    @Override
    public String toString() {
        return "ingredient_list";
    }
}
