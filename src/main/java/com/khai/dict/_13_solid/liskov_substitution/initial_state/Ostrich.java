package com.khai.dict._13_solid.liskov_substitution.initial_state;

public class Ostrich extends Bird {
    @Override
    public void eat() {
        System.out.println("Ostrich is eating");
    }

    @Override
    public void fly() {
        throw new UnsupportedOperationException("Ostrich cannot fly");
    }
}
