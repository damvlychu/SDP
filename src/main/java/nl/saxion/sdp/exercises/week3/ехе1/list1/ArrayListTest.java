package nl.saxion.sdp.exercises.week3.ехе1.list1;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ArrayListTest {
    private MyList list;


    public void setup() {
        list = new MyArrayList();
        for (int i = 0; i < 3; i++)
            list.add("" + i);
    }

    @Test
    public void givenTestList_WhenAddingOneElementAtIndex_ThenArrayIncreasesAndContainsThatElementAtIndex() {
        setup();
        assertEquals(3, list.getSize());
        list.add(1, "Insert");
        assertEquals(4, list.getSize());
        assertEquals("Insert", list.get(1));
    }
    @Test
    public void givenTestList_WhenClear_ReturnEmptyArray() {
        setup();
        list.clear();
        assertEquals(0, list.getSize());
    }
    @Test
    public void givenTestList_WhenRemoveByIndex_ThenRemovesElementAtIndex() {
        setup();
        assertEquals("1",list.remove(1));
    }
    @Test
    public void givenTestList_WhenRemoveByValue_ThenRemovesElementByValueReturnsTrue() {
        setup();
        assertEquals(true,list.remove("1"));
    }
    @Test
    public void givenTestList_WhenLookingForElementByValue_ReturnsCorrectElement() {
        setup();
        assertEquals(true,list.contains("2"));
    }
    @Test
    public void givetTestList_WhenLookingForIndexOfAnObject_ReturnsCorrectIndex() {
        setup();
        assertEquals(0,list.indexOf("0"));
    }
    @Test
    public void whenTestListIsEmpty_ReturnsTrue() {
        list = new MyArrayList();
        assertEquals(true,list.isEmpty());
    }
    @Test
    public void givenTestList_WhenChangingElementValue_ReturnsCorrectElement() {
        setup();
        list.set(0,"ABC");
        assertEquals("ABC",list.get(0));
    }
}