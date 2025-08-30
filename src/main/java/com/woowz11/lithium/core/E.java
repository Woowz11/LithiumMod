package com.woowz11.lithium.core;

public class E extends RuntimeException {
    public E(String Message){ super("LM: " + Message); }
    public E(String Message, Exception e){ super("LM: " + Message, e); }
}
