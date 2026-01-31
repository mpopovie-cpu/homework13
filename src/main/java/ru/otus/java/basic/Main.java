package ru.otus.java.basic;

public class Main {

    public static void main(String[] args) {

        Human human = new Human("Alex");

        Transport car = new Car();
        Transport horse = new Horse();
        Transport bike = new Bike();
        Transport atv = new ATV();

        human.move(5 , Terrain.PLAIN );

        human.sit(car);
        human.move(10 , Terrain.PLAIN );
        human.move(5 , Terrain.SWAMP );
        human.stand();

        // LOCAL class
        class TemporaryTransport implements Transport {

            @Override
            public boolean move(int d , Terrain t ) {
                System.out.println("Temp transport moved ");
                return true ;
            }

            @Override
            public String getName() {
                return "Temp";
            }
        }

        human.sit(new TemporaryTransport());
        human.move(3 , Terrain.FOREST );

        // ANONYMOUS class
        human.sit(new Transport() {

            @Override
            public boolean move(int d , Terrain t ) {
                System.out.println("Anonymous transport go ");
                return true ;
            }

            @Override
            public String getName() {
                return "Anon";
            }
        });

        human.move(2 , Terrain.SWAMP );
    }
}
