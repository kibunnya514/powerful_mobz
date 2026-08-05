package com.mobzking.mobz.skills;

import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class protect {
        @Mod.EventBusSubscriber(modid = "mobzking")
        public class protect_damage{
            @SubscribeEvent
            public static void onHurt(LivingHurtEvent event){
                LivingEntity protectprocces = event.getEntity();
                var skill = protectprocces.getPersistentData();
                if(event.getEntity() instanceof Monster mob&& 0 == skill.getInt("skillnum")){
                    float damage = event.getAmount();
                    float exdamage = damage * 0.8F;
                    event.setAmount(exdamage);
                }
            }
        }
    }
