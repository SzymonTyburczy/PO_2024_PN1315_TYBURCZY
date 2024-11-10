package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import java.util.ArrayList;
import java.util.List;

public class OptionsParser {

    public static List<MoveDirection> modify(String[] args) {
        List<MoveDirection> commands = new ArrayList<>();
        for (String arg : args) {
            MoveDirection move_direction = switch (arg) {
                case "f" -> MoveDirection.FORWARD;
                case "b" -> MoveDirection.BACKWARD;
                case "r" -> MoveDirection.RIGHT;
                case "l" -> MoveDirection.LEFT;
                default -> null;
            };
            if (move_direction != null) {
                commands.add(move_direction);
            }
        }
        return commands;
    }
}
