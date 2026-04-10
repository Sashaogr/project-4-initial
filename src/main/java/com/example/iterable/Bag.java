package com.example.iterable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.function.Consumer;

/**
 * A generic Bag collection that implements the Container interface.
 * A Bag is an unordered collection that allows duplicate elements.
 * This implementation uses an ArrayList as its backing data structure.
 *
 * @param <E> the type of elements held in this Bag
 */
public class Bag<E> implements Container<E> {

    /** The backing data structure for this Bag. */
    private final ArrayList<E> items;

    /**
     * Constructs an empty Bag.
     */
    public Bag() {
        items = new ArrayList<>();
    }

    /**
     * Adds the specified item to this Bag.
     *
     * @param item the element to add (may be null)
     */
    @Override
    public void add(E item) {
        items.add(item);
    }

    /**
     * Removes a single instance of the specified element from this Bag,
     * if it is present.
     *
     * @param item the element to remove
     * @return true if an element was removed, false otherwise
     */
    @Override
    public boolean remove(E item) {
        return items.remove(item);
    }

    /**
     * Returns true if this Bag contains the specified element.
     *
     * @param item the element to search for
     * @return true if this Bag contains the element, false otherwise
     */
    @Override
    public boolean contains(E item) {
        return items.contains(item);
    }

    /**
     * Returns the number of elements in this Bag.
     *
     * @return the number of elements
     */
    @Override
    public int size() {
        return items.size();
    }

    /**
     * Returns true if this Bag contains no elements.
     *
     * @return true if this Bag is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Returns an iterator over the elements in this Bag.
     * The order of iteration is not guaranteed.
     *
     * @return an Iterator over the elements in this Bag
     */
    @Override
    public Iterator<E> iterator() {
        return new BagIterator();
    }

    /**
     * Performs the given action for each element of this Bag.
     *
     * @param action the action to perform on each element
     * @throws NullPointerException if the specified action is null
     */
    @Override
    public void forEach(Consumer<? super E> action) {
        if (action == null) throw new NullPointerException("Action cannot be null");
        for (E item : items) {
            action.accept(item);
        }
    }

    /**
     * Returns a Spliterator over the elements in this Bag.
     *
     * @return a Spliterator over the elements in this Bag
     */
    @Override
    public Spliterator<E> spliterator() {
        return items.spliterator();
    }

    /**
     * Private inner class implementing Iterator for the Bag.
     */
    private class BagIterator implements Iterator<E> {

        /** Current position in the backing list. */
        private int currentIndex = 0;

        /**
         * Returns true if there are more elements to iterate over.
         *
         * @return true if the iteration has more elements
         */
        @Override
        public boolean hasNext() {
            return currentIndex < items.size();
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element
         * @throws NoSuchElementException if no more elements exist
         */
        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in the Bag");
            }
            return items.get(currentIndex++);
        }
    }
}