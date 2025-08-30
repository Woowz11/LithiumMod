package com.woowz11.lithium.register;

import com.woowz11.lithium.core.E;

public class Register {
    public static void Start(){
        try{

            Items.Start();

        } catch (Exception e) {
            throw new E("Произошла ошибка при регистрации!", e);
        }
    }
}
