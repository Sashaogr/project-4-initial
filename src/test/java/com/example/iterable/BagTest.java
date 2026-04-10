package com.example.iterable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.stream.StreamSupport;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for the Bag class.
 * Covers empty bag operations, add/remove/contains, iterator behavior,
 * edge cases, generics, forEach, and spliterator.
 */
public class BagTest {

    private Bag<String> bag;

    @BeforeEach
    void setUp() {
        bag = new Bag<>();
    }

    // -------------------------------------------------------------------------
    // Empty Bag Tests
    // -------------------------------------------------------------------------

    @Test
    void newBagIsEmpty() {
        assertTrue(bag.isEmpty());
    }

    @Test
    void newBagHasSizeZero() {
        assertEquals(0, bag.size());
    }

    @Test
    void newBagDoesNotContainAnyElement() {
        assertFalse(bag.contains("anything"));
    }

    @Test
    void removeFromEmptyBagReturnsFalse() {
        assertFalse(bag.remove("ghost"));
    }

    @Test
    void iteratorOnEmptyBagHasNoNext() {
        Iterator<String> it = bag.iterator();
        assertFalse(it.hasNext());
    }

    @Test
    void iteratorNextOnEmptyBagThrowsNoSuchElementException() {
        Iterator<String> it = bag.iterator();
        assertThrows(NoSuchElementException.class, it::next);
    }

    // -------------------------------------------------------------------------
    // Add Tests
    // -------------------------------------------------------------------------

    @Test
    void addOneElementMakesBagNonEmpty() {
        bag.add("apple");
        assertFalse(bag.isEmpty());
    }

    @Test
    void addOneElementIncreasesSize() {
        bag.add("apple");
        assertEquals(1, bag.size());
    }

    @Test
    void addMultipleElementsTracksCorrectSize() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");
        assertEquals(3, bag.size());
    }

    @Test
    void addDuplicatesAreAllowed() {
        bag.add("apple");
        bag.add("apple");
        bag.add("apple");
        assertEquals(3, bag.size());
    }

    @Test
    void addNullElementIsAllowed() {
        assertDoesNotThrow(() -> bag.add(null));
        assertEquals(1, bag.size());
    }

    // -------------------------------------------------------------------------
    // Contains Tests
    // -------------------------------------------------------------------------

    @Test
    void containsReturnsTrueForAddedElement() {
        bag.add("apple");
        assertTrue(bag.contains("apple"));
    }

    @Test
    void containsReturnsFalseForAbsentElement() {
        bag.add("apple");
        assertFalse(bag.contains("orange"));
    }

    @Test
    void containsReturnsTrueForNull() {
        bag.add(null);
        assertTrue(bag.contains(null));
    }

    @Test
    void containsReturnsFalseForNullWhenAbsent() {
        bag.add("apple");
        assertFalse(bag.contains(null));
    }

    // -------------------------------------------------------------------------
    // Remove Tests
    // -------------------------------------------------------------------------

    @Test
    void removeExistingElementReturnsTrue() {
        bag.add("apple");
        assertTrue(bag.remove("apple"));
    }

    @Test
    void removeExistingElementDecreasesSize() {
        bag.add("apple");
        bag.remove("apple");
        assertEquals(0, bag.size());
    }

    @Test
    void removeNonExistentElementReturnsFalse() {
        bag.add("apple");
        assertFalse(bag.remove("orange"));
    }

    @Test
    void removeNonExistentElementDoesNotChangeSize() {
        bag.add("apple");
        bag.remove("orange");
        assertEquals(1, bag.size());
    }

    @Test
    void removingDuplicateOnlyRemovesOneInstance() {
        bag.add("apple");
        bag.add("apple");
        bag.remove("apple");
        assertEquals(1, bag.size());
        assertTrue(bag.contains("apple"));
    }

    @Test
    void removeNullElement() {
        bag.add(null);
        bag.add("apple");
        assertTrue(bag.remove(null));
        assertEquals(1, bag.size());
        assertFalse(bag.contains(null));
    }

    @Test
    void removingLastElementMakesBagEmpty() {
        bag.add("apple");
        bag.remove("apple");
        assertTrue(bag.isEmpty());
    }

    // -------------------------------------------------------------------------
    // isEmpty / size Tests
    // -------------------------------------------------------------------------

    @Test
    void isEmptyReturnsFalseWhenBagHasElements() {
        bag.add("apple");
        assertFalse(bag.isEmpty());
    }

    @Test
    void isEmptyReturnsTrueAfterRemovingAllElements() {
        bag.add("apple");
        bag.add("banana");
        bag.remove("apple");
        bag.remove("banana");
        assertTrue(bag.isEmpty());
    }

    @Test
    void sizeReflectsAddAndRemoveOperations() {
        bag.add("a");
        bag.add("b");
        bag.add("c");
        bag.remove("b");
        assertEquals(2, bag.size());
    }

    // -------------------------------------------------------------------------
    // Iterator Tests
    // -------------------------------------------------------------------------

    @Test
    void iteratorVisitsAllElements() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        List<String> visited = new ArrayList<>();
        for (String s : bag) {
            visited.add(s);
        }

        assertEquals(3, visited.size());
        assertTrue(visited.contains("apple"));
        assertTrue(visited.contains("banana"));
        assertTrue(visited.contains("cherry"));
    }

    @Test
    void iteratorHasNextReturnsFalseAfterAllElementsVisited() {
        bag.add("apple");
        Iterator<String> it = bag.iterator();
        it.next();
        assertFalse(it.hasNext());
    }

    @Test
    void iteratorNextThrowsAfterExhaustion() {
        bag.add("apple");
        Iterator<String> it = bag.iterator();
        it.next();
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    void twoIndependentIteratorsDoNotInterfere() {
        bag.add("a");
        bag.add("b");
        Iterator<String> it1 = bag.iterator();
        Iterator<String> it2 = bag.iterator();

        assertEquals(it1.next(), it2.next());
        assertTrue(it1.hasNext());
        assertTrue(it2.hasNext());
    }

    @Test
    void iteratorWorksWithSingleElement() {
        bag.add("only");
        Iterator<String> it = bag.iterator();
        assertTrue(it.hasNext());
        assertEquals("only", it.next());
        assertFalse(it.hasNext());
    }

    // -------------------------------------------------------------------------
    // Generics Tests
    // -------------------------------------------------------------------------

    @Test
    void bagWorksWithIntegerType() {
        Bag<Integer> intBag = new Bag<>();
        intBag.add(1);
        intBag.add(2);
        intBag.add(3);
        assertEquals(3, intBag.size());
        assertTrue(intBag.contains(2));
        intBag.remove(2);
        assertFalse(intBag.contains(2));
    }

    @Test
    void bagWorksWithCustomObjectType() {
        Bag<StringBuilder> sbBag = new Bag<>();
        StringBuilder sb1 = new StringBuilder("hello");
        StringBuilder sb2 = new StringBuilder("world");
        sbBag.add(sb1);
        sbBag.add(sb2);
        assertEquals(2, sbBag.size());
        assertTrue(sbBag.contains(sb1));
    }

    // -------------------------------------------------------------------------
    // Extra Credit: forEach Tests
    // -------------------------------------------------------------------------

    @Test
    void forEachVisitsAllElements() {
        bag.add("x");
        bag.add("y");
        bag.add("z");

        List<String> visited = new ArrayList<>();
        bag.forEach(visited::add);

        assertEquals(3, visited.size());
        assertTrue(visited.contains("x"));
        assertTrue(visited.contains("y"));
        assertTrue(visited.contains("z"));
    }

    @Test
    void forEachOnEmptyBagDoesNothing() {
        List<String> visited = new ArrayList<>();
        bag.forEach(visited::add);
        assertTrue(visited.isEmpty());
    }

    @Test
    void forEachWithNullActionThrowsNullPointerException() {
        bag.add("apple");
        assertThrows(NullPointerException.class, () -> bag.forEach(null));
    }

    // -------------------------------------------------------------------------
    // Extra Credit: spliterator Tests
    // -------------------------------------------------------------------------

    @Test
    void spliteratorCanStreamElements() {
        bag.add("alpha");
        bag.add("beta");
        bag.add("gamma");

        long count = StreamSupport.stream(bag.spliterator(), false).count();
        assertEquals(3, count);
    }

    @Test
    void spliteratorFiltersCorrectly() {
        bag.add("apple");
        bag.add("avocado");
        bag.add("banana");

        long startsWithA = StreamSupport.stream(bag.spliterator(), false)
                .filter(s -> s.startsWith("a"))
                .count();
        assertEquals(2, startsWithA);
    }

    @Test
    void spliteratorOnEmptyBagCountsZero() {
        long count = StreamSupport.stream(bag.spliterator(), false).count();
        assertEquals(0, count);
    }

    @Test
    void spliteratorEstimatedSizeMatchesBagSize() {
        bag.add("one");
        bag.add("two");
        Spliterator<String> sp = bag.spliterator();
        assertEquals(2, sp.estimateSize());
    }
}