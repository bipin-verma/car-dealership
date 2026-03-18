package com.codingNinjas.carDealership;

public class SportsCar implements Car {

    private String owner;
    private Tyre tyre;

    public void setTyre(Tyre tyre) {
        this.tyre = tyre;
    }

    @Override
    public String getInfo() {
        return "a sports car " + tyre.getTyreInfo();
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
