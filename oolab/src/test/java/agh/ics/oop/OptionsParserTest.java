package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class OptionsParserTest {

    @Test
    public void testValidCommands() {
        String[] input = {"f", "b", "r", "l"};
        MoveDirection[] expected = {
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT
        };
        MoveDirection[] actual = OptionsParser.modify(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testMixedCommands() {
        String[] input = {"f", "x", "b", "l", "y", "r"};
        MoveDirection[] expected = {
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.LEFT,
                MoveDirection.RIGHT
        };
        MoveDirection[] actual = OptionsParser.modify(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testEmptyCommands() {
        String[] input = {};
        MoveDirection[] expected = {};
        MoveDirection[] actual = OptionsParser.modify(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testNoValidCommands() {
        String[] input = {"x", "y", "z"};
        MoveDirection[] expected = {};
        MoveDirection[] actual = OptionsParser.modify(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOnlyInvalidCommands() {
        String[] input = {"invalid", "commands"};
        MoveDirection[] expected = {};
        MoveDirection[] actual = OptionsParser.modify(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testRepeatedValidCommands() {
        String[] input = {"f", "f", "r", "l", "b"};
        MoveDirection[] expected = {
                MoveDirection.FORWARD,
                MoveDirection.FORWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT,
                MoveDirection.BACKWARD
        };
        MoveDirection[] actual = OptionsParser.modify(input);
        assertArrayEquals(expected, actual);
    }
}
