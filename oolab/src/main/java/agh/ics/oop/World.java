package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import java.util.List;

public class World {
    public static void main(String[] args) {
        List <MoveDirection> commands = OptionsParser.modify(args);
        System.out.println("System wystartowal");
        World.run(commands);
        System.out.println("System zakonczyl dzialanie");
        List<MoveDirection> directions = OptionsParser.modify(args);
        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));
        Simulation simulation = new Simulation(positions, directions);

    }

    public static void run(List<MoveDirection> args) {
        System.out.println("Start");
        int i=0;
        for (MoveDirection arg : args) {

            switch (arg) {
                case FORWARD -> System.out.print("zwierzak idzie do przodu");
                case BACKWARD -> System.out.print("zwierzak idzie do tylu");
                case RIGHT -> System.out.print("zierzak idzie w prawo");
                case LEFT -> System.out.print("zwierzak idzie w lewo");
                default -> System.out.print("Nie ma takiej wartosci:" + arg);
            }
            i++;
            if (args.size() - i>0){
                System.out.println(",");
            }
            else {
                System.out.println("");
            }
        }
        System.out.println("Stop");
    }
}
