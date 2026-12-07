package com.mobzking.touroku;

import com.mobzking.mobz.mobz_AI.brake_block;
import com.mobzking.mobz.mobz_AI.Chace;
import com.mobzking.mobz.mobz_AI.set_block;
import com.mobzking.mobz.mobz_AI.Skelton_chace;
import com.mobzking.mobz.skills.fire_and_buff;
import com.mobzking.mobz.skills.near_player_debuff;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mobzking")
public class addgoals {
    @SubscribeEvent
    public static void onspwan(MobSpawnEvent.FinalizeSpawn event) {
        Mob mobuireruyatu = event.getEntity();
        if (mobuireruyatu instanceof Monster) {
            mobuireruyatu.goalSelector.addGoal(6, new set_block(mobuireruyatu));
            mobuireruyatu.goalSelector.addGoal(5, new Chace(mobuireruyatu));
            mobuireruyatu.goalSelector.addGoal(8, new brake_block(mobuireruyatu));
            mobuireruyatu.goalSelector.addGoal(5, new Skelton_chace(mobuireruyatu));
            mobuireruyatu.goalSelector.addGoal(10, new near_player_debuff((PathfinderMob) mobuireruyatu));
            mobuireruyatu.goalSelector.addGoal(10,new fire_and_buff((PathfinderMob) mobuireruyatu));
        }
    }
}

