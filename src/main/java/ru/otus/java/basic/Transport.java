package ru.otus.java.basic;

public interface Transport {

    boolean move(int distance , Terrain terrain );
    String getName();
}