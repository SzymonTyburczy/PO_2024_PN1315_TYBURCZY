package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OptionsParserTest {

    @Test
    void modifyAllValidDirections() {
        //given
        String[] validDirections = {"f", "b", "l", "r"};
        List<MoveDirection> expectedArray = List.of(MoveDirection.FORWARD, MoveDirection.BACKWARD, MoveDirection.LEFT, MoveDirection.RIGHT);

        // when
        List<MoveDirection> parsedArray = OptionsParser.modify(validDirections);

        //then
        assertEquals(expectedArray, parsedArray);
    }

    @Test
    void modifyEmptyDirections() {
        //given
        String[] emptyArray = {};
        List<MoveDirection> expectedArray = List.of();

        //when
        List<MoveDirection> parsedArray = OptionsParser.modify(emptyArray);

        //then
        assertEquals(expectedArray, parsedArray);
    }

    @Test
    void modifyALLInvalidDirections() {
        //given
        String[] invalidDirections = {"x", "y", "z"};
        List<MoveDirection> expectedArray = List.of();

        //when
        List<MoveDirection> parsedArray = OptionsParser.modify(invalidDirections);

        //then
        assertEquals(expectedArray, parsedArray);
    }

    @Test
    void modifyMixedDirections() {
        //given
        String[] mixedDirections = {"x", "b", "y", "z", "f"};
        List<MoveDirection> expectedArray = List.of(MoveDirection.BACKWARD, MoveDirection.FORWARD);

        //when
        List<MoveDirection> parsedArray = OptionsParser.modify(mixedDirections);

        //then
        assertEquals(expectedArray, parsedArray);
    }
}