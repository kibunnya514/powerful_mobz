package com.mobzking.mobz.skills;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid = "mobzking")
public class attack_debuff {
    @SubscribeEvent
    public static void aaaa(LivingHurtEvent event){
        Entity sufferer = event.getEntity();
        Entity attacker = event.getSource().getEntity();
        if( sufferer instanceof Player && attacker instanceof Monster){
            Player player = (Player) sufferer;
            var check = attacker.getPersistentData();
            if(check.getInt("skillnum") == 5){
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 9));
            }else if(check.getInt("skillnum") == 6){
                int random = ((Monster) attacker).getRandom().nextInt(200)+101;
                player.addEffect(new MobEffectInstance(MobEffects.POISON, random, 0));
            }else if(check.getInt("skillnum") == 9){
                int random = ((Monster) attacker).getRandom().nextInt(200)+101;
                player.addEffect(new MobEffectInstance(MobEffects.WITHER, random, 0));
            }
        }
    }
}
