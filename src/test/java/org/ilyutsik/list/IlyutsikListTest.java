package org.ilyutsik.list;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IlyutsikListTest {

    IlyutsikList<Integer> intList;

    final int intValue = 7;
    final int index = 2;
    int intListSize;

    @BeforeEach
    void setUp() {
        intList = new IlyutsikList<>();
        intList.addLast(1);
        intList.addLast(2);
        intList.addLast(3);
        intList.addLast(4);
        intListSize = 4;
    }

    @Test
    void size() {
        assertEquals(intListSize, intList.size());
    }

    @Test
    void addLast() {
        intList.addLast(intValue);
        assertEquals(intListSize + 1, intList.size());
        assertEquals(intValue, intList.getLast());
    }

    @Test
    void addFirst() {
        intList.addFirst(intValue);
        assertEquals(intListSize + 1, intList.size());
        assertEquals(intValue, intList.getFirst());
    }

    @Test
    void add() {
        intList.add(intValue, index);
        assertEquals(intListSize + 1, intList.size());
        assertEquals(intValue, intList.get(index));
    }

    @Test
    void getFirst() {
        assertEquals(1, intList.getFirst());
    }

    @Test
    void getLast() {
        assertEquals(4, intList.getLast());
    }

    @Test
    void get() {
        assertEquals(2, intList.get(1));
    }

    @Test
    void removeFirst() {
        assertEquals(intListSize, intList.size());
        assertEquals(1, intList.removeFirst());
        assertEquals(intListSize - 1, intList.size());
    }

    @Test
    void removeLast() {
        assertEquals(intListSize, intList.size());
        assertEquals(4, intList.removeLast());
        assertEquals(intListSize - 1, intList.size());
    }

    @Test
    void remove() {
        assertEquals(intListSize, intList.size());
        assertEquals(3, intList.remove(2));
        assertEquals(intListSize - 1, intList.size());
    }

    @Test
    void testToString() {
        assertEquals("[1, 2, 3, 4]", intList.toString());
    }

}
