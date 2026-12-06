package com.mobzking.mobz.skills;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

public class near_player_debuff extends Goal {
    private final PathfinderMob mob;

    public near_player_debuff(PathfinderMob mob) {
        this.mob = mob;

    }

    @Override
    public boolean canUse() {
        LivingEntity entity = this.mob;
        var sloly = entity.getPersistentData();
        int check = sloly.getInt("skillnum");
        if (check == 1 || check == 2 || check == 3) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void tick() {
        Player debuff_player = mob.level().getNearestPlayer(mob, 8);
        if (debuff_player != null) {
            LivingEntity entity = this.mob;
            var sloly = entity.getPersistentData();
            int number = sloly.getInt("skillnum");
            if (number == 1) {
                MobEffectInstance effect = new MobEffectInstance(MobEffects.BLINDNESS, 60, 1);
                debuff_player.addEffect(effect);
            }
            if(number == 2){
                MobEffectInstance effect = new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1);
                debuff_player.addEffect(effect);
            }
            if(number == 3){
                MobEffectInstance effect = new MobEffectInstance(MobEffects.WEAKNESS, 200, 0);
                debuff_player.addEffect(effect);
            }
        }
    }
}
