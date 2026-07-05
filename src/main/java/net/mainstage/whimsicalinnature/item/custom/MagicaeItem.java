package net.mainstage.whimsicalinnature.item.custom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;


public class MagicaeItem extends Item {

    public MagicaeItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getDefaultMaxStackSize() {
        return 1;
    }
}
