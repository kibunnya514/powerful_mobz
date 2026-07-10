package com.mobzking.Player;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class new_player{
    @SubscribeEvent
    public static void onPlayerClone(net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        if (!event.isWasDeath()) return;

        var oldPlayer = event.getOriginal();
        var newPlayer = event.getEntity();

        var oldData = oldPlayer.getPersistentData();
        var newData = newPlayer.getPersistentData();

        // 例：自分で保存してた値を引き継ぐ
        newData.putInt("newlife", oldData.getInt("newlife"));
        newData.putInt("newarmor", oldData.getInt("newarmor"));
    }
    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        Player player = event.getEntity();
        //体力とアーマー値引継ぎ
        var attr = player.getAttribute(Attributes.MAX_HEALTH);
        var attr2 = player.getAttribute(Attributes.ARMOR);
        int life_count = player.getPersistentData().getInt("newlife");
        int armor_count = player.getPersistentData().getInt("newarmor");
        if (attr != null) {
            attr.setBaseValue(attr.getBaseValue() + life_count);
            attr2.setBaseValue(attr2.getBaseValue() + armor_count);
        }
    }

}