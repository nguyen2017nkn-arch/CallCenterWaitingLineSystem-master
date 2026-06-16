/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructure;

/**
 * Custom ArrayDeque implementation for CallCenterWaitingLineSystem.
 * Provides double-ended queue operations with validation and error handling.
 * Uses ArrayList as the underlying data structure.
 *
 * @author Administrator
 * @param <E> The type of elements stored in this deque
 */
import java.util.ArrayList;

public class MyArrayDeque<E> implements MyDeque<E> {
    private final ArrayList<E> coreDeque = new ArrayList<>();

    /**
     * Adds an element to the front of the deque.
     * @param e The element to add
     */
    @Override
    public void addFirst(E e) {
        coreDeque.add(0, e);
    }

    /**
     * Adds an element to the back of the deque.
     * @param e The element to add
     */
    @Override
    public void addLast(E e) {
        coreDeque.add(e);
    }

    /**
     * Removes and returns the first element from the deque.
     * @return The first element, or null if the deque is empty
     */
    @Override
    public E pollFirst() {
        if (coreDeque.isEmpty()) {
            return null;
        }
        return coreDeque.remove(0);
    }

    /**
     * Removes and returns the last element from the deque.
     * @return The last element, or null if the deque is empty
     */
    @Override
    public E pollLast() {
        if (coreDeque.isEmpty()) {
            return null;
        }
        return coreDeque.remove(coreDeque.size() - 1);
    }

    /**
     * Returns the first element without removing it.
     * @return The first element, or null if the deque is empty
     */
    @Override
    public E peekFirst() {
        if (coreDeque.isEmpty()) {
            return null;
        }
        return coreDeque.get(0);
    }

    /**
     * Returns the last element without removing it.
     * @return The last element, or null if the deque is empty
     */
    @Override
    public E peekLast() {
        if (coreDeque.isEmpty()) {
            return null;
        }
        return coreDeque.get(coreDeque.size() - 1);
    }

    /**
     * Returns the number of elements in the deque.
     * @return The size of the deque
     */
    @Override
    public int size() {
        return coreDeque.size();
    }

    /**
     * Checks if the deque is empty.
     * @return true if the deque is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return coreDeque.isEmpty();
    }

    /**
     * Clears all elements from the deque.
     */
    @Override
    public void clear() {
        coreDeque.clear();
    }
}