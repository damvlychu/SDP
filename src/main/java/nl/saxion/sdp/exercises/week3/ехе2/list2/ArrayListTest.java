package nl.saxion.sdp.exercises.week3.ехе2.list2;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ArrayListTest {
    private MyList<Integer> list;


    public void setup() {
        list = new MyArrayList<>();
        for (int i = 0; i < 3; i++)
            list.add(i);
    }

    @Test
    public void givenTestList_WhenAddingOneElementAtIndex_ThenArrayIncreasesAndContainsThatElementAtIndex() {
        setup();
        assertEquals(3, list.getSize());
        list.add(1, 17);
        assertEquals(4, list.getSize());
        assertEquals(17,(int) list.get(1));
    }
    @Test
    public void givenTestList_WhenClear_ThenSizeIsZero() {
        setup();
        list.clear();
        assertEquals(0, list.getSize());

    }
    @Test
    public void givenTestList_WhenLookingForElementWithValue_ReturnsTrue() {
        setup();
        assertEquals(true,list.contains(0));
    }
    @Test
    public void givenTestList_WhenLookingForIndexOfElementReturnsCorrectIndex() {
        setup();
        assertEquals(2,list.indexOf(2));
    }
    @Test
    public void givenTestList_WhenRemovingElementAtIndex_ThenElementAtThisIndexIsDifferent() {
        setup();
        list.remove(1);
        assertEquals(2,(int)list.get(1));
    }
}