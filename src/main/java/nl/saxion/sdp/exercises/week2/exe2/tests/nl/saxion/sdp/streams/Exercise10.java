package nl.saxion.sdp.exercises.week2.exe2.tests.nl.saxion.sdp.streams;


import nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams.*;
import org.junit.Test;


import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;


public class Exercise10 {
    @Test
    public void writeTestsForYouExercises() {
        // Write actual unittests for your stream solutions.
        //  * Rewrite the methods to that they return an answer. (An not just print it, otherwise there is nothing to unittest.)
        //  * Provide other input and determine what the correct answer should be.
        //  * Provide weird input (non of the elements in the list match) en check that the answer is still correct.
        // Add checks for incorrect (null, negative, etc.) input.
        // Write tests that check that the correct exception is thrown.
    }

    @Test
    public void givenHelloWorld_WhenCountingLetters_ThenAnswerIs10() {
        assertEquals(10, Exercise6.countLetters("Hello World"));
    }
    @Test
    public void testCase_Exercise2(){
        List<String> list = Arrays.asList("this", "is", "a", "test");
        assertEquals(8, Exercise2.exercise(list));
    }
    @Test
    public void testCase_Exercise3(){
        List<String> list = Arrays.asList("this", "is", "a", "test");
        assertEquals(8, Exercise3.exercise(list));
    }
    @Test
    public void testCase_Exercise4(){
        List<String> list = Arrays.asList("this", "is", "a", "test");
        assertEquals(2, Exercise4.exercise(list));
    }
    @Test
    public void testCase_Exercise5(){
        List<String> list = Arrays.asList("this", "is", "a", "test");
        assertEquals(2.75, Exercise5.exercise(list));
    }
    @Test
    public void testCase_Exercise6(){
        assertEquals(6, Exercise6.countLetters("sixlet"));
    }
    @Test
    public void testCase_Exercise7(){

    }
}
