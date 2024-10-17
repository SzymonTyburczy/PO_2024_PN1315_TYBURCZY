package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;

public class World {
    public static void main(String[] args) {
        MoveDirection[] commands = OptionsParser.modify(args);
        System.out.println("System wystartowal");
        World.run(commands);
        System.out.println("System zakonczyl dzialanie");
    }

    public static void run(MoveDirection[] args) {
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
            if (args.length - i>0){
                System.out.println(",");
            }
            else {
                System.out.println("");
            }
        }
        System.out.println("Stop");
    }
}