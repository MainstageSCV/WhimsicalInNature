package net.mainstage.whimsicalinnature.tags;

import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class WhimsicalTags {
    public static class Blocks {
        public static final TagKey<Block> INFECTS_AND_SUPPORTS_VEGETATION = createTag("infects_and_supports_vegetation");
        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, WhimsicalInNature.id(name));
        }
    }
}
