package net.mainstage.whimsicalinnature.block.custom;

import com.mojang.serialization.MapCodec;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrowingPlantBodyBlock;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.VoxelShape;

public class InfectedVinesPlantBlock extends GrowingPlantBodyBlock {
    public static final MapCodec<InfectedVinesPlantBlock> CODEC = simpleCodec(InfectedVinesPlantBlock::new);
    private static final VoxelShape SHAPE = Block.column((double)14.0F, (double)0.0F, (double)16.0F);

    public MapCodec<InfectedVinesPlantBlock> codec() {
        return CODEC;
    }

    public InfectedVinesPlantBlock(final BlockBehaviour.Properties properties) {
        super(properties, Direction.DOWN, SHAPE, false);
    }

    protected GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) WhimsicalBlocks.INFECTED_VINES;
    }
}
