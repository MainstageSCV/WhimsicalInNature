package net.mainstage.whimsicalinnature.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.mainstage.whimsicalinnature.block.WhimsicalBlocks;
import net.mainstage.whimsicalinnature.item.WhimsicalItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class WhimsicalRecipeProvider extends FabricRecipeProvider {
    public WhimsicalRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
                shaped(RecipeCategory.DECORATIONS, WhimsicalBlocks.PAXXAN_PLUSH)
                        .pattern("www")
                        .pattern("wgw")
                        .pattern("www")
                        .define('w', Items.GREEN_WOOL)
                        .define('g', Items.GOLD_BLOCK)
                        .group("plushies")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(WhimsicalItems.MAGICAE))
                        .save(output);
                shaped(RecipeCategory.DECORATIONS, WhimsicalBlocks.MAINSTAGE_PLUSH)
                        .pattern("www")
                        .pattern("waw")
                        .pattern("www")
                        .define('w', Items.BLUE_WOOL)
                        .define('a', WhimsicalItems.ASTRAL_ABERRANT)
                        .group("plushies")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(WhimsicalItems.MAGICAE))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "WhimsicalRecipeProvider";
    }
}
