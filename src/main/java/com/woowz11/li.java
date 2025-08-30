package com.woowz11;

import com.woowz11.lithium.ModInfo;
import com.woowz11.lithium.core.E;
import com.woowz11.lithium.object.item.LM_Item;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public class li {
    @Mod(ModInfo.ID) public static class Lithium {
        public Lithium(FMLJavaModLoadingContext Context){
            try{
                LM_Item.RegisterAll(Context);
            } catch (Exception e) {
                throw new E("Произошла ошибка при инициализации мода!", e);
            }
        }
    }
}
