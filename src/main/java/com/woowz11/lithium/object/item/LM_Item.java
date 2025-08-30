package com.woowz11.lithium.object.item;

import com.woowz11.lithium.ModInfo;
import net.minecraft.world.item.Item;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public abstract class LM_Item extends Item {
    private static final DeferredRegister<Item> Register = DeferredRegister.create(ForgeRegistries.ITEMS, ModInfo.ID);
    static { Register.register(FMLJavaModLoadingContext.get().getModEventBus()); }

    public final String ID;
    public final RegistryObject<Item> RegistrySource;

    public LM_Item(String ID, Properties Properties){
        super(Properties); this.ID = ID;

        this.RegistrySource = Register.register(ID, () -> this);
    }
}
