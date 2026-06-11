package nl.saxion.sdp.exercises.list1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayListTest {
    private MyList list;

    @BeforeEach
    public void setup() {
        list = new MyArrayList();
        for (int i = 0; i < 3; i++)
            list.add("" + i);
    }

    @Test
    public void givenTestList_WhenAddingOneElementAtIndex_ThenArrayIncreasesAndContainsThatElementAtIndex() {
        assertEquals(3, list.getSize());
        list.add(1, "Insert");
        assertEquals(4, list.getSize());
        assertEquals("Insert", list.get(1));
    }
}