package com.mobzking.Player;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
public class player_debuff_process {
@SubscribeEvent
public static void player_hurt(LivingHurtEvent event) {
        Entity attacker = event.getSource().getEntity();

        if (!(attacker instanceof Monster monster)) {
            return;
        }

        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        int random = monster.getRandom().nextInt(10);

        if (random == 0) {
            CompoundTag data = player.getPersistentData();
            data.putInt("bleeding", 8);
        }
    }
}