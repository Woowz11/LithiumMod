package com.woowz11.lithium.object.item;

public class TestItem extends LM_Item {
    public static final TestItem Source = new TestItem();

    private TestItem(){
        super("test_item", new Properties().stacksTo(16));
    }
}
