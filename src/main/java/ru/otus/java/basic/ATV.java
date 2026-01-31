package ru.otus.java.basic;

public class ATV implements FuelBased {

    private int fuel = 70 ;

    @Override
    public boolean move(int distance , Terrain terrain ) {

        if (fuel < distance ) {
            System.out.println("ATV no fuel ");
            return false ;
        }

        fuel -= distance ;
        System.out.println("ATV moved " + distance + " km ");
        return true ;
    }

    @Override
    public int getFuel() {
        return fuel ;
    }

    @Override
    public String getName() {
        return "ATV";
    }
}
