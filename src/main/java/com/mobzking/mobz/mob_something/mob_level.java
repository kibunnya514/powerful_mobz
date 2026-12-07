package com.mobzking.mobz.mob_something;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = "mobzking")
public class mob_level {
    @SubscribeEvent
    public static void mobchange(MobSpawnEvent.FinalizeSpawn event) {
        double health = 25;
        double attack = 4;
        LivingEntity mob = event.getEntity();
        Level mobmob = mob.level();
        long time_dificulity =mobmob.getLevelData().getGameTime() / 24000L;
        long adddificulity = time_dificulity/25;
        if(mob instanceof Monster){
            //スキル抽選、１０％で今のところ１０種類のスキルがあったりなかったり
            int skillcheck = mob.getRandom().nextInt(100);//確率調整
            var newskill = mob.getPersistentData();
            if(skillcheck < 10){
                newskill.putInt("skillnum", skillcheck);
            }else{
                newskill.putInt("skillnum",100);
            }
            //ステータス変更
            double level = mob.getRandom().nextInt(15+(int)time_dificulity);
            if(skillcheck > 10) {
                mob.setCustomName(Component.literal("LV" + (int) level + " " + mob.getName().getString()));
            }else{
                switch (skillcheck) {
                    case 0:
                        mob.setCustomName(Component.literal("[Protecter] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 1:
                        mob.setCustomName(Component.literal("[Blinder] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 2:
                        mob.setCustomName(Component.literal("[Binder] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 3:
                        mob.setCustomName(Component.literal("[Weakener] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 4:
                        mob.setCustomName(Component.literal("[Berserker] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 5:
                        mob.setCustomName(Component.literal("[Stunner] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 6:
                        mob.setCustomName(Component.literal("[Poisoner] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 7:
                        mob.setCustomName(Component.literal("[regenerator] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 8:
                        mob.setCustomName(Component.literal("[Martyr] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                    case 9:
                        mob.setCustomName(Component.literal("[Witherer] " + "LV" + (int) level + " " + mob.getName().getString()));
                        break;
                }
            }
            level = (level * 0.1) + 0.5;
            //HP
            mob.getAttribute(Attributes.MAX_HEALTH)
                    .setBaseValue(health*level);
            mob.setHealth((float) (health*level));
            //索敵
            mob.getAttribute(Attributes.FOLLOW_RANGE)
                    .setBaseValue(256.0D);
            //攻撃
            mob.getAttribute(Attributes.ATTACK_DAMAGE)
                    .setBaseValue(attack*level);
        }
    }
}
