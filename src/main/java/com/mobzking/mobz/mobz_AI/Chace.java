package com.mobzking.mobz.mobz_AI;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;


public class Chace extends Goal {

    private final Mob mob;

    public Chace(Mob mob) {
        this.mob = mob;
    }

    private int attackCooldown = 0;

    @Override
    public boolean canUse() {
        BlockPos pos = mob.blockPosition().below();
        BlockState state = mob.level().getBlockState(pos);
        {
            return true;
        }
    }

    int count = 0;

    @Override
    public void tick() {
        Player player = mob.level().getNearestPlayer(mob, 256);//追跡距離
        Player nameplatecheck = mob.level().getNearestPlayer(mob, 4);//モブのネームプレートがどの程度見えるか
        count--;
        if (player != null) {
            if (mob instanceof ZombifiedPiglin || mob instanceof Zombie || mob instanceof WitherSkeleton || mob instanceof PiglinBrute || mob instanceof Vindicator || mob instanceof Drowned || mob instanceof Spider) {
                double player_x = player.getX();
                double player_y = player.getY();
                double player_z = player.getZ();
                if (mob.getTarget() == null) {
                    mob.setTarget(player);
                }
                    mob.getMoveControl().setWantedPosition(player_x, player_y, player_z, 1.6);
            }
        }
        if (nameplatecheck != null) {
            mob.setCustomNameVisible(true);
        } else {
            mob.setCustomNameVisible(false);
        }
        if (mob instanceof Creeper) {
            if (player != null) {
                double player_x = player.getX();
                double player_y = player.getY();
                double player_z = player.getZ();
                mob.getMoveControl().setWantedPosition(player_x, player_y, player_z, 1.6);
                if (mob.level().isClientSide()) {
                    var attributeInstance = mob.getAttribute(Attributes.FOLLOW_RANGE);
                    if (attributeInstance != null) {
                        attributeInstance.setBaseValue(256.0D);
                    }
                    float explosionRadius = 3.0F;
                    mob.level().explode(
                            mob,
                            mob.getX(), mob.getY(), mob.getZ(),
                            explosionRadius,
                            net.minecraft.world.level.Level.ExplosionInteraction.MOB // 設定に従ってブロック破壊
                    );
                    // 2. 爆発と同時にクリーパー自身を消去する (これを忘れると幽霊が残る)
                    mob.discard();
                }
            }
        }
        LivingEntity target = this.mob.getTarget();
        if (target == null) return;
        this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
        if (attackCooldown > 0) {
            attackCooldown--;
        }
        double distSq = this.mob.distanceToSqr(target);
        // 距離が近くてクールダウンが0なら攻撃
        if (distSq <= 1.75D && attackCooldown <= 0) {
            this.mob.swing(InteractionHand.MAIN_HAND); // 腕を振る演出
            this.mob.doHurtTarget(target);
            attackCooldown = 20; // 1秒（20tick）待機
        }
    }
}

