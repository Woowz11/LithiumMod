package com.woowz11.lithium.object.item;

import net.minecraft.world.item.Item;

public class TestItem extends LM_Item {
    public static String ID = "test_item";
    public static TestItem Item = new TestItem();

    public TestItem(){
        super(ID, new Item.Properties().stacksTo(16));
    }
}
