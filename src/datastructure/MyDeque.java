/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package datastructure;

/**
 * Interface for a Double-Ended Queue (Deque) data structure.
 * Allows insertion and removal from both ends of the queue.
 * @param <E> The type of elements stored in this deque
 */
public interface MyDeque<E> {
    /**
     * Adds an element to the front of the deque.
     * @param e The element to add
     */
    void addFirst(E e);
    
    /**
     * Adds an element to the back of the deque.
     * @param e The element to add
     */
    void addLast(E e);
    
    /**
     * Removes and returns the first element from the deque.
     * @return The first element
     */
    E pollFirst();
    
    /**
     * Removes and returns the last element from the deque.
     * @return The last element
     */
    E pollLast();
    
    /**
     * Returns the first element without removing it.
     * @return The first element
     */
    E peekFirst();
    
    /**
     * Returns the last element without removing it.
     * @return The last element
     */
    E peekLast();
    
    /**
     * Returns the number of elements in the deque.
     * @return The size of the deque
     */
    int size();
    
    /**
     * Checks if the deque is empty.
     * @return true if the deque is empty, false otherwise
     */
    boolean isEmpty();
    
    /**
     * Clears all elements from the deque.
     */
    void clear();
}
