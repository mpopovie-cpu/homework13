package ru.otus.java.basic;

public class Horse implements Transport {

    private int power = 40 ;

    @Override
    public boolean move(int distance , Terrain terrain ) {

        if (terrain == Terrain.SWAMP ) {
            System.out.println("Horse cant go to swamp ");
            return false ;
        }

        if (power < distance ) {
            System.out.println("Horse is tired ");
            return false ;
        }

        power -= distance ;
        System.out.println("Horse runned " + distance + " km ");
        return true ;
    }

    @Override
    public String getName() {
        return "Horse";
    }
}
