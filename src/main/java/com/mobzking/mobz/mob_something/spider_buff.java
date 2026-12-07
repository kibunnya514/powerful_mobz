package com.mobzking.mobz.mob_something;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid = "mobzking")
public class spider_buff {
    @SubscribeEvent
    public static void spider_buff(LivingEvent.LivingTickEvent event){
    Entity entity = event.getEntity();
    if(entity instanceof Spider){
        if(entity.tickCount % 20 == 0) {
            int random = ((Spider) entity).getRandom().nextInt(50);
            if (random == 0) {
                Player player = entity.level().getNearestPlayer(entity, 8);
                if (player != null) {
                    BlockPos playerpos = player.blockPosition();
                    entity.level().setBlock(playerpos, Blocks.COBWEB.defaultBlockState(), 3);
                }
            }
        }
    }
    }
}
