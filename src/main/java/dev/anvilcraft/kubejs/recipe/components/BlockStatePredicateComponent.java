package dev.anvilcraft.kubejs.recipe.components;

import com.mojang.serialization.Codec;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;

public record BlockStatePredicateComponent() implements RecipeComponent<BlockStatePredicate> {
    public static final BlockStatePredicateComponent INSTANCE = new BlockStatePredicateComponent();
    public static final ResourceKey<RecipeComponentType<?>> TYPE = RecipeComponentType.key(
        AnvilCraft.of("block_state_predicate")
    );

    @Override
    public ResourceKey<RecipeComponentType<?>> type() {
        return TYPE;
    }

    @Override
    public Codec<BlockStatePredicate> codec() {
        return BlockStatePredicate.CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(BlockStatePredicate.class);
    }

    @Override
    public String toString() {
        return "block_state_predicate";
    }
}
