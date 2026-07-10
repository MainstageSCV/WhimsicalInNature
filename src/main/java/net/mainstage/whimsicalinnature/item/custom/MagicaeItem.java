package net.mainstage.whimsicalinnature.item.custom;

import net.mainstage.whimsicalinnature.particle.WhimsicalParticles;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;


public class MagicaeItem extends Item {

    public MagicaeItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getDefaultMaxStackSize() {
        return 1;
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if (slot != null) {
            if (slot.getType() == EquipmentSlot.Type.HAND) {
                // Hey pax! Dino here, the reason you got a piss beam going in 1 specific direction is because your random gets rounded to 0
                // Math.random() gives a result between 0 and 1 which below 0.5 gets rounded to 0
                // This has actually been helpful for me to spawn a particle going in a direction instead of an area
                level.sendParticles(WhimsicalParticles.CRYSTAL_SHATTER_PARTICLE, owner.getX(), owner.getY(), owner.getZ(), (int) Math.round(Math.random()), 1, 1, 1, 0.1);
            }
        }
        super.inventoryTick(itemStack, level, owner, slot);
    }



}
