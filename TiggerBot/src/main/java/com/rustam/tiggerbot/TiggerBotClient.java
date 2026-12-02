package com.rustam.tiggerbot;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import org.lwjgl.glfw.GLFW;

public final class TiggerBotClient implements ClientModInitializer {
    private static KeyBinding toggleKey;
    private static boolean enabled = false;
    private static int attackCooldown = 0;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.tiggerbot.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_0,
                "category.tiggerbot"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> tick(client));
    }

    private static void tick(MinecraftClient client) {
        while (toggleKey.wasPressed()) {
            enabled = !enabled;
            if (client.player != null) {
                client.player.sendMessage(
                        net.minecraft.text.Text.literal("TiggerBot: " + (enabled ? "ON" : "OFF")),
                        true
                );
            }
        }

        if (attackCooldown > 0) attackCooldown--;
        if (!enabled || client.player == null || client.world == null || client.interactionManager == null) return;
        if (client.currentScreen != null || attackCooldown > 0) return;
        if (!(client.crosshairTarget instanceof EntityHitResult hit)) return;

        Entity target = hit.getEntity();
        if (!(target instanceof ZombieEntity) && !(target instanceof PlayerEntity)) return;
        if (target == client.player || !target.isAlive()) return;
        if (client.player.squaredDistanceTo(target) > 25.0) return; // 5-block range

        client.interactionManager.attackEntity(client.player, target);
        client.player.swingHand(Hand.MAIN_HAND);
        attackCooldown = 10; // about two attacks per second; normal game cooldown still applies
    }
}
