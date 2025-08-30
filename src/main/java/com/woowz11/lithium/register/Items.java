package com.woowz11.lithium.register;

import com.woowz11.lithium.ModInfo;
import com.woowz11.lithium.core.E;
import com.woowz11.lithium.object.item.TestItem;
import com.woowz11.lm;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class Items {
    public static final DeferredRegister<Item> Register = DeferredRegister.create(ForgeRegistries.ITEMS, ModInfo.ID);

    public static final TestItem TEST_ITEM = new TestItem();

    public static void Start(){
        try{
            Register.register(lm.Lithium.FML_Loading.getModEventBus());
        } catch (Exception e) {
            throw new E("Произошла ошибка при регистрации предметов!", e);
        }
    }
}
