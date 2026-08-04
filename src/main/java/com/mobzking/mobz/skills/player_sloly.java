package com.mobzking.mobz.skills;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

import java.util.EnumSet;

public class player_sloly extends Goal {
    private final PathfinderMob mob;
    public player_sloly(PathfinderMob mob) {
        this.mob = mob;

    }
    @Override
    public boolean canUse() {
        LivingEntity entity = this.mob;
        var sloly = entity.getPersistentData();
        if (sloly.getInt("skill") == 1) {
            return true;
        }else{
            return false;
        }
    }
    @Override
    public void tick() {
        Player debuff_player = mob.level().getNearestPlayer(mob, 8);
        if(debuff_player != null){
            MobEffectInstance effect = new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1);
            debuff_player.addEffect(effect);
        }
    }
}
