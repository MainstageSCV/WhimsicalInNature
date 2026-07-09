package net.mainstage.whimsicalinnature.block.custom;

import com.mojang.serialization.MapCodec;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.NetherVines;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class InfectedVinesBlock extends GrowingPlantHeadBlock {
    public static final MapCodec<InfectedVinesBlock> CODEC = simpleCodec(InfectedVinesBlock::new);
    private static final VoxelShape SHAPE = Block.column((double)8.0F, (double)9.0F, (double)16.0F);

    public MapCodec<InfectedVinesBlock> codec() {
        return CODEC;
    }

    public InfectedVinesBlock(final BlockBehaviour.Properties properties) {
        super(properties, Direction.DOWN, SHAPE, false, 0.1);
    }



    protected int getBlocksToGrowWhenBonemealed(final RandomSource random) {
        return NetherVines.getBlocksToGrowWhenBonemealed(random);
    }

    protected Block getBodyBlock() {
        return WhimsicalBlocks.INFECTED_VINES_PLANT;
    }

    protected boolean canGrowInto(final BlockState state) {
        return NetherVines.isValidGrowthState(state);
    }
}
