package nl.saxion.sdp.exercises.week3.exe4.recursiveList;

import org.junit.Test;

import static org.junit.Assert.*;

public class RecursiveTest {

    private RecursiveList<Integer> list;

    private void setup() {
        list = new MyRecursiveList<>();
        list.add(1);
        list.add(2);
        list.add(3);
    }

    @Test
    public void givenList_whenAdd_thenCountIncreases() {
        setup();

        assertEquals(3, list.getCount());

        list.add(4);

        assertEquals(4, list.getCount());
    }

    @Test
    public void givenList_whenContains_thenTrue() {
        setup();

        assertTrue(list.contains(2));
        assertFalse(list.contains(99));
    }

    @Test
    public void givenList_whenRemove_thenElementGone() {
        setup();

        assertTrue(list.remove(2));
        assertFalse(list.contains(2));
    }

    @Test
    public void givenList_whenClear_thenEmpty() {
        setup();

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.getCount());
    }

    @Test
    public void givenList_whenRemoveFirstElement_thenStillWorks() {
        setup();

        list.remove(1);

        assertFalse(list.contains(1));
    }
}