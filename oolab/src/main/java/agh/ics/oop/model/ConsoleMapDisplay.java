package agh.ics.oop.model;

import agh.ics.oop.World;

public class ConsoleMapDisplay implements MapChangeListener{
    private int updatesCounter = 0;

    @Override
    public void mapChanged(WorldMap map, String message) {
        synchronized (System.out){
        updatesCounter++;
        System.out.printf("Map ID: %s | Updates so far: %d%n", map.getId(), updatesCounter);
        System.out.println("Messege: " +  message);
        System.out.println(map.toString());
        System.out.println("---------------------------------------------------");
    }
    }
}