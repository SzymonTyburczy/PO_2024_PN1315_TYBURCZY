package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import java.util.Arrays;

public class OptionsParser {

    public static MoveDirection[] modify(String[] args) {
        MoveDirection[] commands = new MoveDirection[args.length];
        int index = 0;
        for (String arg : args) {
            MoveDirection move_direction =
                    switch (arg) {
                        case "f" -> MoveDirection.FORWARD;
                        case "b" -> MoveDirection.BACKWARD;
                        case "r" -> MoveDirection.RIGHT;
                        case "l" -> MoveDirection.LEFT;
                        default -> MoveDirection.UNEXPECTEDVALUE;
                    };
            if (move_direction != MoveDirection.UNEXPECTEDVALUE) {
                commands[index] = move_direction;
                index++;
            }
        }
        return Arrays.copyOfRange(commands, 0, index);
    }
}