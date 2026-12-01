package dev.anvilcraft.kubejs;

import com.mojang.logging.LogUtils;
import dev.anvilcraft.kubejs.event.CheckIntegrationLoadedEventListener;
import net.minecraft.resources.Identifier;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(AnvilCraftKubeJSMod.MOD_ID)
public class AnvilCraftKubeJSMod {
    public static final String MOD_ID = "anvilcraft_kubejs";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AnvilCraftKubeJSMod() {
        NeoForge.EVENT_BUS.register(CheckIntegrationLoadedEventListener.class);
    }

    public static Identifier of(String path) {
        return Identifier.fromNamespaceAndPath(AnvilCraftKubeJSMod.MOD_ID, path);
    }
}
