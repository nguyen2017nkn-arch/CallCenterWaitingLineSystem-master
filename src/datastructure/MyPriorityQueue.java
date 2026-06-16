/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package datastructure;

/**
 *
 * @author Administrator
 */
public interface MyPriorityQueue<E extends Comparable<E>> {
    void enqueue(E item);
    E dequeue();
    E peek();
    int size();
    boolean isEmpty();
    void clear();
    E poll();
    boolean offer(E e);
}
