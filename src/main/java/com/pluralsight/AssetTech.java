package com.pluralsight;

import java.util.ArrayList;

public class AssetTech {
    public static void main(String[] args) {
        House house = new House("small house","04/05/2020",5000.00,"NY",2,50,20);
        Vehicle vehicle = new Vehicle("sample","01/06/2021",2000.00,"Tesla",2020,67);
        ArrayList<Asset> assets = new ArrayList<>();

        assets.add(house);
        assets.add(vehicle);
    }
}
