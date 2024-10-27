package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.MapDirection;
public class World {
    public static void main(String[] args) {
        MoveDirection[] commands = OptionsParser.modify(args);
        System.out.println("System wystartowal");
        World.run(commands);
        System.out.println("System zakonczyl dzialanie\n");

        Vector2d position1 = new Vector2d(1, 2);
        System.out.println(position1);
        Vector2d position2 = new Vector2d(-2, 1);
        System.out.println(position2);
        System.out.println(position1.add(position2));

        MapDirection direction = MapDirection.EAST;
        System.out.println(direction.toString());
        System.out.println(direction.next());
        System.out.println(direction.previous());
        System.out.println(direction.toUnitVector());
    }

    public static void run(MoveDirection[] args) {
        System.out.println("Start");
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case FORWARD -> System.out.print("zwierzak idzie do przodu");
                case BACKWARD -> System.out.print("zwierzak idzie do tylu");
                case RIGHT -> System.out.print("zwierzak idzie w prawo");
                case LEFT -> System.out.print("zwierzak idzie w lewo");
            }
            if (i < args.length - 1) {
                System.out.println(", ");
            }
        }
        System.out.println("\nStop");
    }

}
