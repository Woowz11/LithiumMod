package com.woowz11.lithium.register;

import com.woowz11.lithium.ModInfo;
import com.woowz11.lithium.core.E;
import com.woowz11.lithium.object.item.LM_Item;
import com.woowz11.lm;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;
import org.reflections.util.FilterBuilder;

import java.lang.reflect.Field;

public class Items {
    public static final DeferredRegister<Item> Register = DeferredRegister.create(ForgeRegistries.ITEMS, ModInfo.ID);

    public static void Start(){
        try{
            Reflections R = new Reflections(new ConfigurationBuilder()
                    .setUrls(ClasspathHelper.forPackage("com.woowz11.lithium.object.item"))
                    .filterInputsBy(new FilterBuilder().includePackage("com.woowz11.lithium.object.item"))
                    .setScanners(Scanners.SubTypes)
            );

            for(Class<? extends LM_Item> C : R.getSubTypesOf(LM_Item.class)){
                try {
                    Field IDf = C.getField("ID");
                    String ID  = (String) IDf.get(null);

                    RegistryObject<Item> RO = Register.register(ID, () -> {
                        try{
                            return C.getDeclaredConstructor().newInstance().Create();
                        } catch (Exception e) {
                            throw new E("Произошла ошибка при регистрации предмета [" + ID + "]!", e);
                        }
                    });

                    Field Sourcef = C.getField("Source");
                    Sourcef.set(null, RO);

                } catch (Exception e) {
                    throw new E("Не получилось зарегистрировать предмет [" + C.getSimpleName() + "]!", e);
                }
            }

            Register.register(lm.Lithium.FML_Loading.getModEventBus());

        } catch (Exception e) {
            throw new E("Произошла ошибка при регистрации предметов!", e);
        }
    }
}
