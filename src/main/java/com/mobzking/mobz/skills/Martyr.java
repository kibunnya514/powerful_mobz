package com.mobzking.mobz.skills;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Vex;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mobzking")
public class Martyr {
    @SubscribeEvent
    public static void Martyr(LivingDeathEvent event){
        Entity mob = event.getEntity();
        var monster = mob.getPersistentData();
        if(monster.getInt("skillnum") == 8){
            if (mob.level() instanceof ServerLevel serverLevel) {
                for (int i = 0; i < 3; i++) {
                    // 1. 術者の周囲（半径2ブロック以内など）にランダムな召喚位置を決める
                    BlockPos spawnPos = mob.getOnPos();
                    // 2. ヴェックスを生成
                    Vex vex = EntityType.VEX.create(serverLevel);
                    if (vex != null) {
                        vex.moveTo(spawnPos, 0.0F, 0.0F);

                        // 3. 装備や基本ステータスをバニラ仕様で初期化（これがないと剣を持たない）
                        vex.finalizeSpawn(
                                serverLevel,
                                serverLevel.getCurrentDifficultyAt(spawnPos),
                                MobSpawnType.MOB_SUMMONED,
                                null,
                                null
                        );

                        // 4. 召喚主（オーナー）と活動範囲・寿命を設定
                        vex.setOwner((Mob) mob);
                        vex.setBoundOrigin(spawnPos);
                        vex.setLimitedLife(120); // 30〜120秒で自壊

                        // 5. ワールドに追加
                        serverLevel.addFreshEntityWithPassengers(vex);
                    }
                }
            }
        }
    }
}
