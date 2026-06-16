/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructure;

import java.util.PriorityQueue;

/**
 *
 * @author Administrator
 * @param <T>
 */
import java.util.PriorityQueue;

public class MyMinHeap<E extends Comparable<E>> implements MyPriorityQueue<E> {
    private final PriorityQueue<E> coreHeap = new PriorityQueue<>();

    public MyMinHeap() {}

    @Override
    public void enqueue(E item) {
        coreHeap.add(item);
    }

    @Override
    public E dequeue() {
        return coreHeap.poll();
    }

    @Override
    public E peek() {
        return coreHeap.peek();
    }

    @Override
    public int size() {
        return coreHeap.size();
    }

    @Override
    public boolean isEmpty() {
        return coreHeap.isEmpty();
    }

    @Override
    public void clear() {
        coreHeap.clear();
    }
    
    @Override
    public E poll(){
        return coreHeap.poll();
    }
    
    @Override
    public boolean offer(E e){
        return coreHeap.offer(e);
    }
}