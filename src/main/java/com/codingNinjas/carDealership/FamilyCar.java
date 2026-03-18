package com.codingNinjas.carDealership;

public class FamilyCar implements Car {

    private String owner;
    private final Tyre tyre;

    public FamilyCar(Tyre tyre) {
        this.tyre = tyre;
    }

    @Override
    public String getInfo() {
        return "a family car " + tyre.getTyreInfo();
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
