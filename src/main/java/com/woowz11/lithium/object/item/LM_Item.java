package com.woowz11.lithium.object.item;

import com.woowz11.lithium.register.Items;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public abstract class LM_Item extends Item {
    private final String ID;
    public LM_Item(String ID, Item.Properties Properties){
        super(Properties);
        this.ID = ID;
    }

    public static RegistryObject<Item> Register(){
        return Items.Register.register(ID, this::new);
    }
}
