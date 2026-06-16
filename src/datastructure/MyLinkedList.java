/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructure;

/**
 *
 * @author Administrator
 */
import java.util.LinkedList;

public class MyLinkedList<E> implements MyList<E>, MyDeque<E> {
    private final LinkedList<E> coreList = new LinkedList<>();

    public MyLinkedList() {}

    // ===== MyList Interface Implementation =====

    /**
     * Adds an element to the end of the list.
     * @param item The element to add
     */
    @Override
    public void add(E item) {
        coreList.add(item);
    }

    /**
     * Adds an element at the specified index.
     * @param index The position where the element should be inserted
     * @param item The element to add
     */
    @Override
    public void add(int index, E item) {
        coreList.add(index, item);
    }

    /**
     * Gets the element at the specified index.
     * @param index The position of the element
     * @return The element at the index, or null if index is out of bounds
     */
    @Override
    public E get(int index) {
        if (index < 0 || index >= coreList.size()) {
            return null;
        }
        return coreList.get(index);
    }

    /**
     * Removes and returns the element at the specified index.
     * @param index The position of the element to remove
     * @return The removed element, or null if index is out of bounds
     */
    @Override
    public E remove(int index) {
        if (index < 0 || index >= coreList.size()) {
            return null;
        }
        return coreList.remove(index);
    }

    /**
     * Removes the first occurrence of the specified element.
     * @param item The element to remove
     * @return true if the element was found and removed, false otherwise
     */
    @Override
    public boolean remove(E item) {
        return coreList.remove(item);
    }

    /**
     * Returns the number of elements in the list.
     * @return The size of the list
     */
    @Override
    public int size() {
        return coreList.size();
    }

    /**
     * Checks if the list is empty.
     * @return true if the list is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return coreList.isEmpty();
    }

    /**
     * Checks if the list contains the specified element.
     * @param item The element to search for
     * @return true if the element is in the list, false otherwise
     */
    @Override
    public boolean contains(E item) {
        return coreList.contains(item);
    }

    /**
     * Returns the index of the first occurrence of the specified element.
     * @param item The element to search for
     * @return The index of the element, or -1 if not found
     */
    @Override
    public int indexOf(E item) {
        return coreList.indexOf(item);
    }

    /**
     * Clears all elements from the list.
     */
    @Override
    public void clear() {
        coreList.clear();
    }

    // ===== MyDeque Interface Implementation =====

    /**
     * Adds an element to the front of the deque.
     * @param e The element to add
     */
    @Override
    public void addFirst(E e) {
        coreList.addFirst(e);
    }

    /**
     * Adds an element to the back of the deque.
     * @param e The element to add
     */
    @Override
    public void addLast(E e) {
        coreList.addLast(e);
    }

    /**
     * Removes and returns the first element from the deque.
     * @return The first element, or null if the deque is empty
     */
    @Override
    public E pollFirst() {
        if (coreList.isEmpty()) {
            return null;
        }
        return coreList.removeFirst();
    }

    /**
     * Removes and returns the last element from the deque.
     * @return The last element, or null if the deque is empty
     */
    @Override
    public E pollLast() {
        if (coreList.isEmpty()) {
            return null;
        }
        return coreList.removeLast();
    }

    /**
     * Returns the first element without removing it.
     * @return The first element, or null if the deque is empty
     */
    @Override
    public E peekFirst() {
        if (coreList.isEmpty()) {
            return null;
        }
        return coreList.getFirst();
    }

    /**
     * Returns the last element without removing it.
     * @return The last element, or null if the deque is empty
     */
    @Override
    public E peekLast() {
        if (coreList.isEmpty()) {
            return null;
        }
        return coreList.getLast();
    }
}