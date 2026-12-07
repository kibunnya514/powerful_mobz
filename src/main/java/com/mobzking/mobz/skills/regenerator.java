package com.mobzking.mobz.skills;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid = "mobzking")
public class regenerator {
    @SubscribeEvent
    public static void regenerator(LivingEvent.LivingTickEvent event){
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide() || !(entity instanceof Monster mob)) {
            return;
        }
        var persition = entity.getPersistentData();
        if(mob.tickCount % 20 == 0 && persition.getInt("skillnum") == 7 )
        mob.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20, 0));
    }
}
