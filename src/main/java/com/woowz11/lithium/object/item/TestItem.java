package com.woowz11.lithium.object.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public class TestItem extends LM_Item {
    public static final String ID = "test_item";
    public static RegistryObject<Item> Source;

    @Override public Item Create(){
        return new Item(new Item.Properties().stacksTo(16));
    }
}
