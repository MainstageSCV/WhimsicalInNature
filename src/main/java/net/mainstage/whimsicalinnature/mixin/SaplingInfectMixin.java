package net.mainstage.whimsicalinnature.mixin;

import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.tags.WhimsicalTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(SaplingBlock.class)
abstract class SaplingInfectMixin {
	@Inject(at = @At("HEAD"), method = "randomTick", cancellable = false)
	private static void injected(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
		if (level.getBlockState(pos.below()).getBlock() == Blocks.SCULK && level.getBlockState(pos).getBlock() != WhimsicalBlocks.INFECTED_SAPLING && level.getBlockState(pos).tags().anyMatch(Predicate.isEqual(BlockTags.SAPLINGS))) {
			level.playSound(null, pos, SoundEvents.ZOMBIE_VILLAGER_CURE, SoundSource.BLOCKS);
			level.setBlockAndUpdate(pos, WhimsicalBlocks.INFECTED_SAPLING.defaultBlockState());
			level.sendParticles(ParticleTypes.SCULK_SOUL, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 8, 0, 0, 0, 0.1);
		}
	}
}

@Mixin(VegetationBlock.class)
abstract class SaplingPlaceOnSculkMixin{
	@Inject(at = @At("RETURN"), method = "mayPlaceOn", cancellable = true)
	private static void injected(BlockState state, BlockGetter level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(state.is(WhimsicalTags.Blocks.INFECTS_AND_SUPPORTS_VEGETATION));

	}
}