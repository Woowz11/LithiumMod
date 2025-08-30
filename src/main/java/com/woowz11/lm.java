package com.woowz11;

import com.woowz11.lithium.ModInfo;
import com.woowz11.lithium.core.E;
import com.woowz11.lithium.register.Register;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public class lm {
    @Mod(ModInfo.ID) public static class Lithium {
        public static FMLJavaModLoadingContext FML_Loading;

        public Lithium(FMLJavaModLoadingContext Context){
            try{
                FML_Loading = Context;

                Register.Start();

            } catch (Exception e) {
                throw new E("Произошла ошибка при инициализации мода!", e);
            }
        }
    }
}
