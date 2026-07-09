package net.mainstage.whimsicalinnature.worldgen;//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//


import com.mojang.serialization.MapCodec;
import net.mainstage.whimsicalinnature.WhimsicalInNature;
import net.mainstage.whimsicalinnature.mixin.TreeDecoratorTypeInvoker;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class WhimsicalTreeDecoratorType<P extends TreeDecorator> {

    public static final TreeDecoratorType<InfectedBlossomDecorator> INFECTED_BLOSSOM_DECORATOR = TreeDecoratorTypeInvoker.callRegister("whimsicalinnature:infected_blossom", InfectedBlossomDecorator.CODEC);

    public static void registerTreeDecoratorTypes() {
        WhimsicalInNature.LOGGER.info("Registering Tree Decorator Types for " + WhimsicalInNature.MOD_ID);
    }
}
