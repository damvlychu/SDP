package nl.saxion.sdp.streams;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
