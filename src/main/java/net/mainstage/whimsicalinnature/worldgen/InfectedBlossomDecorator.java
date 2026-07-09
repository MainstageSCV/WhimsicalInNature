package net.mainstage.whimsicalinnature.worldgen;


import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.block.custom.InfectedBlossomBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class InfectedBlossomDecorator extends TreeDecorator {
    public static final MapCodec<InfectedBlossomDecorator> CODEC = RecordCodecBuilder.mapCodec((i) -> i.group(Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter((p) -> p.probability), Codec.intRange(0, 16).fieldOf("exclusion_radius_xz").forGetter((p) -> p.exclusionRadiusXZ), Codec.intRange(0, 16).fieldOf("exclusion_radius_y").forGetter((p) -> p.exclusionRadiusY), Codec.intRange(1, 16).fieldOf("required_empty_blocks").forGetter((p) -> p.requiredEmptyBlocks), ExtraCodecs.nonEmptyList(Direction.CODEC.listOf()).fieldOf("directions").forGetter((p) -> p.directions)).apply(i,InfectedBlossomDecorator::new));
    protected final float probability;
    protected final int exclusionRadiusXZ;
    protected final int exclusionRadiusY;
    protected final int requiredEmptyBlocks;
    protected final List<Direction> directions;


    public InfectedBlossomDecorator(final float probability, final int exclusionRadiusXZ, final int exclusionRadiusY, final int requiredEmptyBlocks, final List<Direction> directions) {
        this.probability = probability;
        this.exclusionRadiusXZ = exclusionRadiusXZ;
        this.exclusionRadiusY = exclusionRadiusY;
        this.requiredEmptyBlocks = requiredEmptyBlocks;
        this.directions = directions;
    }

    public void place(final TreeDecorator.Context context) {
        Set<BlockPos> propaguleBlacklist = new HashSet();
        RandomSource random = context.random();

        for(BlockPos leafPos : Util.shuffledCopy(context.leaves(), random)) {
            Direction direction = (Direction)Util.getRandom(this.directions, random);
            BlockPos placementPos = leafPos.relative(direction);
            if (!propaguleBlacklist.contains(placementPos) && random.nextFloat() < this.probability && this.hasRequiredEmptyBlocks(context, leafPos, direction)) {
                BlockPos corner1 = placementPos.offset(-this.exclusionRadiusXZ, -this.exclusionRadiusY, -this.exclusionRadiusXZ);
                BlockPos corner2 = placementPos.offset(this.exclusionRadiusXZ, this.exclusionRadiusY, this.exclusionRadiusXZ);

                for(BlockPos inPos : BlockPos.betweenClosed(corner1, corner2)) {
                    propaguleBlacklist.add(inPos.immutable());
                }
                AttachFace face = AttachFace.CEILING;
                switch (direction) {
                    case UP:
                        face = AttachFace.CEILING;
                    case DOWN:
                        face = AttachFace.FLOOR;
                    case EAST, NORTH, SOUTH, WEST:
                        face = AttachFace.WALL;
                }
                if (InfectedBlossomBlock.canAttach(context.level(), leafPos, direction)) {
                    context.setBlock(placementPos, WhimsicalBlocks.INFECTED_BLOSSOM.defaultBlockState().setValue(InfectedBlossomBlock.FACE, face).setValue(InfectedBlossomBlock.FACING, direction.getOpposite()));
                }

            }
        }

    }


    private boolean hasRequiredEmptyBlocks(final TreeDecorator.Context context, final BlockPos leafPos, final Direction direction) {
        for(int i = 1; i <= this.requiredEmptyBlocks; ++i) {
            BlockPos offsetPos = leafPos.relative(direction, i);
            if (!context.isAir(offsetPos)) {
                return false;
            }
        }

        return true;
    }

    protected TreeDecoratorType<?> type() {
        return TreeDecoratorType.ATTACHED_TO_LEAVES;
    }
}

