package com.kryticy;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KryticyClient implements ClientModInitializer {
    public static KeyBinding guiKey;
    public static boolean sprint = true, fullbright = true, aim = true;

    @Override
    public void onInitializeClient() {
        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.kryticy.gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "Kryticy"));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.player == null) return;

            if (sprint && mc.player.input.playerInput.forward()
                && mc.player.getHungerManager().getFoodLevel() > 6)
                mc.player.setSprinting(true);

            if (fullbright && mc.options != null)
                mc.options.getGamma().setValue(10.0);

            if (aim && mc.world != null) {
                mc.world.getPlayers().stream()
                    .filter(p -> p != mc.player && mc.player.distanceTo(p) < 6)
                    .findFirst()
                    .ifPresent(p -> mc.player.lookAt(
                        net.minecraft.command.argument.EntityAnchorArgumentType.EntityAnchor.EYES,
                        p.getPos()));
            }

            while (guiKey.wasPressed()) {
                if (mc.currentScreen == null) mc.setScreen(new KryticyGui());
            }
        });
    }
}
