package net.mainstage.whimsicalinnature.entity.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class TheSpongeEntity extends LivingEntity {
    int age;
    int lookTimer = 0;

    public TheSpongeEntity(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        age++;

        super.tick();
        float absHorVelo = (float) (Math.abs(this.getDeltaMovement().x) + Math.abs(this.getDeltaMovement().z));
        this.yBodyRot += (absHorVelo)*15;

        this.setDeltaMovement(this.getDeltaMovement().scale(0.995));

        this.setDeltaMovement(this.getDeltaMovement().x, Math.max(-0.15, this.getDeltaMovement().y), this.getDeltaMovement().z);

        if (lookTimer > 0) lookTimer--;

        if (level() instanceof ServerLevel serverLevel && lookTimer == 0) {
            for (Player player : serverLevel.getNearbyPlayers(TargetingConditions.DEFAULT, this, this.getBoundingBox().inflate(50))) {
                if (this.isLookingAtMe(player, 0.5f, false, true, new double[]{this.getEyeY(), this.getY() + (double)0.5F * (double)this.getScale(), (this.getEyeY() + this.getY()) / (double)2.0F})) {
                    lookTimer = 80;
                    break;
                }
            }
        }

        if (Math.random() < 0.003 && lookTimer == 0 && !level().isClientSide()) {
            this.setDeltaMovement(this.getDeltaMovement().x+(-0.5+Math.random())*0.25, this.getDeltaMovement().y+0.08, this.getDeltaMovement().z+(-0.5+Math.random())*0.25);
        }




    }



    @Override
    protected void tickHeadTurn(float yBodyRotT) {

    }



    @Override
    public boolean shouldDiscardFriction() {
        return true;
    }


    public static AttributeSupplier.Builder createAttributes() {
        return createLivingAttributes().add(Attributes.STEP_HEIGHT, (double)0.0F);
    }

    @Override
    public HumanoidArm getMainArm() {
        return HumanoidArm.RIGHT;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.005;
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float damageModifier, DamageSource damageSource) {
        this.setDeltaMovement(this.getDeltaMovement().x, 10*fallDistance/2, this.getDeltaMovement().z);
        return false;
    }



    @Override
    public boolean shouldShowName() {
        return false;
    }

    @Override
    public boolean isNoGravity() {
        return false;
    }


    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        if (source.getEntity() instanceof Player player) {
            Vec3 rotation = player.getViewVector(1).scale(0.1);
            this.setDeltaMovement(rotation.x, rotation.y+0.1, rotation.z);

            this.setYHeadRot(player.getYRot());
            this.setYRot(player.getYRot());
            this.setYBodyRot(player.getYRot());
        }
        return false;
    }
}
