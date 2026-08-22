package com.mobzking.mobz.skills;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

public class fire_and_buff extends Goal {
    private final PathfinderMob mob;

    public fire_and_buff(PathfinderMob mob) {
        this.mob = mob;

    }
    boolean cannot = true;
    @Override
    public boolean canUse() {
        LivingEntity entity = this.mob;
        var skill = entity.getPersistentData();
        if (skill.getInt("skillnum") == 3 && cannot == true) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void tick() {
        cannot = false;
        LivingEntity entity = this.mob;
        mob.setSecondsOnFire(1);
        MobEffectInstance effect1 = new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 3);
        mob.addEffect(effect1);
        MobEffectInstance effect2 = new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 4);
        mob.addEffect(effect2);
    }
}
