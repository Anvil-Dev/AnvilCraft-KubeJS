package dev.anvilcraft.kubejs.recipe.components;

import com.mojang.serialization.Codec;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.ResourceKey;

public record ChanceBlockStateComponent() implements RecipeComponent<ChanceBlockState> {
    public static final ChanceBlockStateComponent INSTANCE = new ChanceBlockStateComponent();
    public static final ResourceKey<RecipeComponentType<?>> TYPE = RecipeComponentType.key(
        AnvilCraft.of("chance_block_state")
    );

    @Override
    public ResourceKey<RecipeComponentType<?>> type() {
        return TYPE;
    }

    @Override
    public Codec<ChanceBlockState> codec() {
        return ChanceBlockState.CODEC.codec();
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(ChanceBlockState.class);
    }

    @Override
    public String toString() {
        return "chance_block_state";
    }
}
