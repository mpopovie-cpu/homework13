package ru.otus.java.basic;


    public class Car implements FuelBased {

        private int fuel = 50 ;

        @Override
        public boolean move(int distance , Terrain terrain ) {

            if (terrain == Terrain.FOREST || terrain == Terrain.SWAMP ) {
                System.out.println("Car cant drive here ");
                return false ;
            }

            if (fuel < distance ) {
                System.out.println("Car has no fuel ");
                return false ;
            }

            fuel -= distance ;
            System.out.println("Car drived " + distance + " km ");
            return true ;
        }

        @Override
        public int getFuel() {
            return fuel ;
        }

        @Override
        public String getName() {
            return "Car";
        }
    }


