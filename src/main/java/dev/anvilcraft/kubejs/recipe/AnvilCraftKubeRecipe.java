package dev.anvilcraft.kubejs.recipe;

import dev.latvian.mods.kubejs.recipe.KubeRecipe;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.RecipeValidationContext;
import dev.latvian.mods.rhino.util.HideFromJS;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

public abstract class AnvilCraftKubeRecipe extends KubeRecipe {
    @HideFromJS
    public <T> T computeIfAbsent(RecipeKey<T> key, Supplier<T> supplier) {
        @Nullable T value = getValue(key);
        if (value == null) {
            T t = supplier.get();
            setValue(key, t);
            return t;
        }
        return value;
    }

    @HideFromJS
    public static ItemStackTemplate toItemStackTemplate(ItemStack stack) {
        return stack.isEmpty() ? new ItemStackTemplate(Items.AIR) : ItemStackTemplate.fromNonEmptyStack(stack);
    }

    protected abstract void validate();

    @Override
    public void validate(RecipeValidationContext cx) {
        super.validate(cx);
        this.validate();
    }
}
