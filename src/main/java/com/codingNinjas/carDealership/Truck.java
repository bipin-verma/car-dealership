package com.codingNinjas.carDealership;

public class Truck implements Car {

    private String owner;
    private final Tyre tyre;

    public Truck(Tyre tyre) {
        this.tyre = tyre;
    }

    @Override
    public String getInfo() {
        return "a truck " + tyre.getTyreInfo();
    }

    @Override
    public void setOwnerName(String name) {
        this.owner = name;
    }

    @Override
    public String getOwnerName() {
        return owner;
    }

}
