package com.woowz11.lithium.register;

import com.woowz11.lithium.ModInfo;
import com.woowz11.lithium.core.E;
import com.woowz11.lithium.object.item.LM_Item;
import com.woowz11.lm;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder

import java.lang.reflect.Field;

public class Items {
    public static final DeferredRegister<Item> Register = DeferredRegister.create(ForgeRegistries.ITEMS, ModInfo.ID);

    public static void Start(){
        try{

            Register.register(lm.Lithium.FML_Loading.getModEventBus());

        } catch (Exception e) {
            throw new E("Произошла ошибка при регистрации предметов!", e);
        }
    }
}
