package agh.ics.oop;
import agh.ics.oop.model.*;
import java.util.*;
import java.util.List;

public class World {
    public static void main(String[] args) {
        try {
//            List<MoveDirection> directions = OptionsParser.modify(args);
//
//            List<Vector2d> positions1 = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
//            List<Vector2d> positions2 = List.of(new Vector2d(1, 1), new Vector2d(4, 4));
//
//            AbstractWorldMap map1 = new GrassField(10);
//            AbstractWorldMap map2 = new RectangularMap(5, 5);
//
//            map1.addObserver(new ConsoleMapDisplay());
//            map2.addObserver(new ConsoleMapDisplay());
//
//            Simulation simulation1 = new Simulation(positions1, directions, map1);
//            Simulation simulation2 = new Simulation(positions2, directions, map2);
//
//            List<Simulation> simulations = new ArrayList<>();
//            simulations.add(simulation1);
//            simulations.add(simulation2);
            List<MoveDirection> directions = OptionsParser.modify(args);

            List<Simulation> simulations = new ArrayList<>();
            for(int i = 0; i<=0; i++){
                List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
                AbstractWorldMap map1 = new GrassField(10);
                AbstractWorldMap map2 = new RectangularMap(5, 5);
                map1.addObserver(new ConsoleMapDisplay());
                map2.addObserver(new ConsoleMapDisplay());
                Simulation simulation1 = new Simulation(positions, directions, map1);
                Simulation simulation2 = new Simulation(positions, directions, map2);
                simulations.add(simulation1);
                simulations.add(simulation2);
            }


            SimulationEngine engine = new SimulationEngine(simulations);

            engine.runAsyncInThreadPool();

            engine.awaitSimulationsEnd();

            System.out.println("System done.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }



    }

    public static void run(MoveDirection[] directions) {
        for (MoveDirection direction : directions) {
            switch (direction) {
                case FORWARD -> System.out.println("Zwierzak idzie do przodu");
                case BACKWARD -> System.out.println("Zwierzak idzie do tyłu");
                case LEFT -> System.out.println("Zwierzak skręca w lewo");
                case RIGHT -> System.out.println("Zwierzak skręca w prawo");
            }
        }
    }
}