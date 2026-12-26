package dev.pulse.beardance;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class BearDanceClient implements ClientModInitializer {
    private static KeyBinding toggleKey;
    private static boolean dancing;
    private static float danceTicks;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.beardance.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                KeyBinding.Category.create(Identifier.of("beardance", "main"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                dancing = !dancing;
                if (dancing) danceTicks = 0.0F;
            }
            if (dancing && client.player != null) {
                danceTicks += 1.0F;
            }
        });
    }

    public static boolean isDancing() {
        return dancing;
    }

    public static float getDanceTicks() {
        return danceTicks;
    }
}
