package com.khai.dict._13_solid.liskov_substitution.final_state;

public class Ostrich implements Bird {

    @Override
    public void eat() {
        System.out.println("Ostrich is eating");
    }
}
