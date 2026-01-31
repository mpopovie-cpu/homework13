package ru.otus.java.basic;

public class Bike implements Transport {

    @Override
    public boolean move(int distance , Terrain terrain ) {

        if (terrain == Terrain.SWAMP ) {
            System.out.println("Bike stucked in swamp ");
            return false ;
        }

        System.out.println("Bike passed " + distance + " km ");
        return true ;
    }

    @Override
    public String getName() {
        return "Bike";
    }
}

