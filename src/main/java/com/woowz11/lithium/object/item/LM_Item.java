package com.woowz11.lithium.object.item;

import com.woowz11.lithium.ModInfo;
import com.woowz11.lithium.core.E;
import net.minecraft.world.item.Item;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class LM_Item {
    private static final DeferredRegister<Item> Register = DeferredRegister.create(ForgeRegistries.ITEMS, ModInfo.ID);
    private static final List<LM_Item> AddedItems = new ArrayList<>();

    private final String __ID;
    private final Class<? extends Item> Clazz;
    private final List<Object> Args;

    public LM_Item(String ID, Class<? extends Item> Clazz, Object... Args){
        System.out.println("NEW " + ID);

        this.__ID  = ID  ;
        this.Clazz = Clazz;
        this.Args = Arrays.stream(Args).toList();

        AddedItems.add(this);
    }

    private void Register(){
        try{
            System.out.println("register " + __ID);
            RegistryObject<Item> RO = Register.register(__ID, () -> {
                try{
                    if(Args.isEmpty()){
                        return Clazz.getDeclaredConstructor().newInstance();
                    }else{
                        return Clazz.getDeclaredConstructor(Args.stream().map(Object::getClass).toArray(Class[]::new)).newInstance(Args.toArray());
                    }
                } catch (Exception e) {
                    throw new E("Произошла ошибка при создании предмета [" + __ID + "]!", e);
                }
            });

            Field SourceF = this.getClass().getField("Source");
            System.out.println(SourceF);
            SourceF.set(null, RO);
        } catch (Exception e) {
            throw new E("Не получилось зарегистрировать предмет [" + __ID + "]!", e);
        }
    }

    public static void RegisterAll(FMLJavaModLoadingContext Context){
        try{
            System.out.println("register");
            for(LM_Item I : AddedItems){ I.Register(); }
            Register.register(Context.getModEventBus());
        } catch (Exception e) {
            throw new E("Не получилось зарегистрировать предметы!", e);
        }
    }
}
