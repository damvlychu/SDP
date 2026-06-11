package nl.saxion.sdp.exercises.list2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArrayListTest {
    private MyList<Integer> list;

    @BeforeEach
    public void setup() {
        list = new MyArrayList<>();
        for (int i = 0; i < 3; i++)
            list.add(i);
    }

    @Test
    public void givenTestList_WhenAddingOneElementAtIndex_ThenArrayIncreasesAndContainsThatElementAtIndex() {
        assertEquals(3, list.getSize());
        list.add(1, 17);
        assertEquals(4, list.getSize());
        assertEquals(17, list.get(1));
    }
}