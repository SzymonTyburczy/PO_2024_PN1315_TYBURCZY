package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import java.util.ArrayList;
import java.util.List;

public class OptionsParser {

    public static List<MoveDirection> modify(String[] args) {
        List<MoveDirection> commands = new ArrayList<>();
        for (String arg : args) {
            switch (arg) {
                case "f" -> commands.add(MoveDirection.FORWARD);
                case "b" -> commands.add(MoveDirection.BACKWARD);
                case "l" -> commands.add(MoveDirection.LEFT);
                case "r" -> commands.add(MoveDirection.RIGHT);
                default -> {throw new IllegalArgumentException("Illegal move specification: " + arg);}
            }
        }
        return commands;
    }
}
