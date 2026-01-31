package ru.otus.java.basic;

public class Human {

    private String name ;
    private Transport currentTransport ;

    public Human(String name ) {
        this.name = name ;
    }

    public void sit(Transport transport ) {
        currentTransport = transport ;
        System.out.println(name + " sit on " + transport.getName() );
    }

    public void stand() {
        System.out.println(name + " standed off ");
        currentTransport = null ;
    }

    public boolean move(int distance , Terrain terrain ) {

        if (currentTransport == null ) {
            System.out.println(name + " walked " + distance + " km ");
            return true ;
        }

        return currentTransport.move(distance , terrain );
    }
}

