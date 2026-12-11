package com.speedcrystalegit;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;

public class SpeedCrystalLegitClient
        implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        HudElementRegistry.attachElementBefore(
            VanillaHudElements.CHAT,
            Identifier.fromNamespaceAndPath(
                "speedcrystalegit", "crystal_hud"
            ),
            (graphics, tickCounter) -> {

                Minecraft mc = Minecraft.getInstance();

                if (mc.player == null) return;

                int crystals = mc.player.getInventory()
                    .countItem(Items.END_CRYSTAL);

                int totems = mc.player.getInventory()
                    .countItem(Items.TOTEM_OF_UNDYING);

                graphics.drawString(
                    mc.font,
                    Component.literal("SpeedCrystalLegit"),
                    8, 8, 0x55FFFF
                );

                graphics.drawString(
                    mc.font,
                    Component.literal("Cristales: " + crystals),
                    8, 20, 0xFFFFFF
                );

                graphics.drawString(
                    mc.font,
                    Component.literal("Totems: " + totems),
                    8, 32, 0xFFFF55
                );
            }
        );
    }
}
