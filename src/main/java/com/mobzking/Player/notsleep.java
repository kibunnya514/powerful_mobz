package com.mobzking.Event;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerSleepInBedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mobzking")
public class notsleep{

    @SubscribeEvent
    public static void onSleep(PlayerSleepInBedEvent event) {

        Player player = event.getEntity();

        // サーバー側だけで実行
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        // ベッドの位置をリスポーン地点に設定
        serverPlayer.setRespawnPosition(
                serverPlayer.level().dimension(), // ディメンション
                event.getPos(),                   // ベッドの位置
                player.getYRot(),                 // 向き
                false,                            // リスポーン強制
                true                              // メッセージ表示
        );
        // 「近くにモンスターがいるので眠れない」
        event.setResult(Player.BedSleepingProblem.NOT_SAFE);
    }
}