package dev.anvilcraft.kubejs.wrapper;

import dev.latvian.mods.kubejs.error.KubeRuntimeException;
import net.minecraft.IdentifierException;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.Nullable;

public interface BlockWrapper {
    static @Nullable Block fromString(@Nullable Object o) {
        if (o instanceof Block block) {
            return block;
        } else if (o == null) {
            return null;
        }

        String s = String.valueOf(o);

        try {
            return BuiltInRegistries.BLOCK.getValue(Identifier.parse(s));
        } catch (IdentifierException e) {
            throw new KubeRuntimeException(e);
        }
    }
}
