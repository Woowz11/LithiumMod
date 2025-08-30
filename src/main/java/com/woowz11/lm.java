package com.woowz11;

import com.woowz11.lithium.ModInfo;
import com.woowz11.lithium.core.E;
import com.woowz11.lithium.object.item.TestItem;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public class lm {
    @Mod(ModInfo.ID) public static class Lithium {
        public Lithium(FMLJavaModLoadingContext Context){
            try{
                System.out.println("GOVNO: " + TestItem.Source.ID);
            } catch (Exception e) {
                throw new E("Произошла ошибка при инициализации мода!", e);
            }
        }
    }
}
