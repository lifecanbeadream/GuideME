package guideme.internal.hotkey;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import guideme.GuidesCommon;
import guideme.internal.GuideMEClient;

// adds a hotkey to open the guide name given in the config
public final class OpenProvidedGuideHotkey {
    private static final KeyMapping OPEN_PROVIDED_GUIDE_MAPPING = new KeyMapping(
        "key.guideme.wholeguide",
        KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,
        InputConstants.KEY_H,
        "key.guideme.category"
    );

    public static KeyMapping getHotkey() {
        return OPEN_PROVIDED_GUIDE_MAPPING;
    }

     public static void init() {
         NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> {
            while (OPEN_PROVIDED_GUIDE_MAPPING.consumeClick()) {
                Minecraft minecraft = Minecraft.getInstance();

                if (minecraft.player == null) {
                    return;
                }

                GuidesCommon.openGuide(minecraft.player, GuideMEClient.instance().getDefaultGuideLocation());
            }
        });
    }
}
