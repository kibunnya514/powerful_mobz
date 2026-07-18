package com.mobzking.Player;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mobzking")
public class nether_debuff {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if (player.level().dimension() == Level.NETHER) {
            //ネザーにいるときの処理
            if (player.tickCount % 100 == 0) {
                EquipmentSlot slot0 = EquipmentSlot.HEAD;
                EquipmentSlot slot1 = EquipmentSlot.CHEST;
                EquipmentSlot slot2 = EquipmentSlot.LEGS;
                EquipmentSlot slot3 = EquipmentSlot.FEET;
                ItemStack armorStack0 = player.getItemBySlot(slot0);
                ItemStack armorStack1 = player.getItemBySlot(slot1);
                ItemStack armorStack2 = player.getItemBySlot(slot2);
                ItemStack armorStack3 = player.getItemBySlot(slot3);
                if (armorStack0.isDamageableItem()) {
                    // 耐久を 2 減らす（壊れたら防具がパリンと割れるエフェクトが出ます）
                    armorStack0.hurtAndBreak(1, player, (p) -> {
                        p.broadcastBreakEvent(slot0);
                    });
                }
                if (armorStack1.isDamageableItem()) {
                    // 耐久を 2 減らす（壊れたら防具がパリンと割れるエフェクトが出ます）
                    armorStack1.hurtAndBreak(1, player, (p) -> {
                        p.broadcastBreakEvent(slot0);
                    });
                }
                if (armorStack2.isDamageableItem()) {
                    // 耐久を 2 減らす（壊れたら防具がパリンと割れるエフェクトが出ます）
                    armorStack2.hurtAndBreak(1, player, (p) -> {
                        p.broadcastBreakEvent(slot0);
                    });
                }
                if (armorStack3.isDamageableItem()) {
                    // 耐久を 2 減らす（壊れたら防具がパリンと割れるエフェクトが出ます）
                    armorStack3.hurtAndBreak(1, player, (p) -> {
                        p.broadcastBreakEvent(slot0);
                    });
                }
            }
        }
    }
}
