package net.mainstage.whimsicalinnature.block.custom;

import com.mojang.serialization.MapCodec;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.sound.WhimsicalSounds;
import net.minecraft.advancements.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.server.commands.AdvancementCommands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;
import java.util.function.Function;

public class SpectralFireBlock extends BaseFireBlock {

    public SpectralFireBlock(Properties properties, float fireDamage) {
        super(properties, fireDamage);
    }



    public MapCodec<SpectralFireBlock> codec() {
        return null;
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean isPrecise) {
        super.entityInside(state, level, pos, entity, effectApplier, isPrecise);

        if (entity.is(EntityType.ITEM)) {
            entity = (ItemEntity) entity;
            if (((ItemEntity) entity).getItem().is(WhimsicalBlocks.PAXXAN_PLUSH.asItem()) ) {
                AABB box = new AABB(pos.getX() - 5, pos.getY() - 5, pos.getZ() - 5, pos.getX() + 5, pos.getY() + 5, pos.getZ() + 5);
                for (Player player: level.getEntitiesOfClass(Player.class, box)) {
                    /*ServerPlayer serverPlayer = (ServerPlayer) player;
                    serverPlayer.getAdvancements().award()
                    AdvancementHolder advancement = new AdvancementHolder(WhimsicalInNature.id("killed_paxxan"),);
                    AdvancementProgress progress = serverPlayer.getAdvancements().getOrStartProgress(advancement);
                    if (progress.isDone()) {
                        break;
                    } else {
                        for(String criterion : progress.getRemainingCriteria()) {
                            serverPlayer.getAdvancements().award(advancement, criterion);
                        }
                    }*/
                }
                level.playSound(null, pos, WhimsicalSounds.PAXXAN_PLUSH_SCREAM, SoundSource.BLOCKS, 0.5f, ((float) Math.random() / 4) + 0.875f);
            } else if (((ItemEntity) entity).getItem().is(WhimsicalBlocks.MAINSTAGE_PLUSH.asItem()) ) {
                level.playSound(null, pos, WhimsicalSounds.MAIN_PLUSH_SCREAM, SoundSource.BLOCKS, 0.5f, ((float) Math.random() / 4) + 0.875f);
            }
        }
    }

    protected BlockState getStateForPlacement(final BlockGetter level, final BlockPos pos) {
        BlockPos below = pos.below();
        BlockState belowState = level.getBlockState(below);
        if (!this.canBurn(belowState) && !belowState.isFaceSturdy(level, below, Direction.UP)) {
            BlockState result = this.defaultBlockState();
            return result;
        } else {
        return this.defaultBlockState();
        }
    }
    @Override
    protected boolean canBurn(BlockState state) {
        return false;
    }

}
