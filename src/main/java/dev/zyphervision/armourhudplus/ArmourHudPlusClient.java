package dev.zyphervision.armourhudplus;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

public final class ArmourHudPlusClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((drawContext, tickCounter) ->
                renderArmorNumbers(drawContext));
    }

    private static void renderArmorNumbers(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        ItemStack[] armor = {
            client.player.getEquippedStack(EquipmentSlot.HEAD),
            client.player.getEquippedStack(EquipmentSlot.CHEST),
            client.player.getEquippedStack(EquipmentSlot.LEGS),
            client.player.getEquippedStack(EquipmentSlot.FEET)
        };

        int x = 8;
        int y = context.getScaledWindowHeight() - 54;

        for (ItemStack stack : armor) {
            if (!stack.isEmpty()) {
                String value;
                int color;

                if (stack.isDamageable()) {
                    int remaining = stack.getMaxDamage() - stack.getDamage();
                    value = Integer.toString(remaining);
                    float ratio = (float) remaining / stack.getMaxDamage();
                    color = ratio <= 0.10f ? 0xFFFF5555
                            : ratio <= 0.25f ? 0xFFFFAA00
                            : 0xFF55FF55;
                } else {
                    value = "∞";
                    color = 0xFFFFFFFF;
                }

                context.drawTextWithShadow(client.textRenderer, value, x, y, color);
            }
            y += 12;
        }
    }
}
