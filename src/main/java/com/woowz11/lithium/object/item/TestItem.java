package com.woowz11.lithium.object.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public class TestItem extends LM_Item {
    public static final TestItem Raw = new TestItem();
    public static final String ID = "test_item";
    public static RegistryObject<Item> Source;

    private TestItem(){ super(ID, Item.class, new Item.Properties().stacksTo(16)); }
}