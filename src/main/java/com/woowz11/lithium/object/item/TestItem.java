package com.woowz11.lithium.object.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public class TestItem extends LM_Item {
    public static final String ID = "test_item";
    public static RegistryObject<Item> Source;

    protected TestItem(){ super(
            ID,
            Item.class,
            new Item.Properties().stacksTo(16)
    ); }
}