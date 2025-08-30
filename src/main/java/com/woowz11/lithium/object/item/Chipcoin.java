package com.woowz11.lithium.object.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public class Chipcoin extends LM_Item {
    public static final String ID = "chipcoin";
    public static RegistryObject<Item> Source;

    protected Chipcoin(){ super(
            ID,
            Item.class,
            new Item.Properties()
    ); }
}