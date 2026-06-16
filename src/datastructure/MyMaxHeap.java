/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructure;

import java.time.LocalDateTime;
import java.util.ArrayList;
import model.CallerNode;
/**
 *
 * @author Administrator
 */


public class MyMaxHeap{
    // implement Heap with Array
    private final ArrayList<CallerNode> heap = new ArrayList<>();
    
    // HashMap enhance performance 
    private final MyHashMap<String, Integer> nodeIndexMap = new MyHashMap<>();

    public boolean isEmpty() {
        return heap.isEmpty();
    }
    
    private void swap(int i, int j) {
        // swap on Heap
        CallerNode temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
       
        // swap on Map
        nodeIndexMap.put(heap.get(i).getCallerId(), i);
        nodeIndexMap.put(heap.get(j).getCallerId(), j);
    }

    public void enqueue(CallerNode node) {
        heap.add(node);
        int currentIndex = heap.size() - 1;
        
        // don't forget the Map :D
        nodeIndexMap.put(node.getCallerId(), currentIndex);
        
        upHeap(currentIndex);
    }

    public CallerNode dequeue() {
        if (isEmpty()) return null;

        CallerNode root = heap.get(0);
        
        CallerNode lastNode = heap.remove(heap.size() - 1);
        nodeIndexMap.remove(root.getCallerId()); 

        if (!heap.isEmpty()) {
            heap.set(0, lastNode);
            nodeIndexMap.put(lastNode.getCallerId(), 0); 
            downHeap(0); 
        }
        return root;
    }

    private void upHeap(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            
            // Nếu điểm của Node hiện tại LỚN HƠN Node cha -> Hoán đổi
            if (heap.get(index).getPriorityScore() > heap.get(parentIndex).getPriorityScore()) {
                swap(index, parentIndex);
                index = parentIndex; // Tiếp tục kiểm tra lên trên
            } else {
                break; // Đã đúng vị trí Max-Heap
            }
        }
    }

    private void downHeap(int index) {
        int size = heap.size();
        
        while (index < size) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int largest = index;

            if (leftChild < size && heap.get(leftChild).getPriorityScore() > heap.get(largest).getPriorityScore()) {
                largest = leftChild;
            }

            if (rightChild < size && heap.get(rightChild).getPriorityScore() > heap.get(largest).getPriorityScore()) {
                largest = rightChild;
            }

            if (largest != index) {
                swap(index, largest);
                index = largest;
            } else {
                break; 
            }
        }
    }

    public boolean contains(String callerId) {
        return nodeIndexMap.containsKey(callerId);
    }

    public LocalDateTime getEnqueueTime(String callerId) {
        if (!contains(callerId)) return LocalDateTime.now();
        int index = nodeIndexMap.get(callerId); 
        return heap.get(index).getEnqueueTime();
    }

    public void updatePriority(String callerId, int newPriorityScore) {
        if (!contains(callerId)) return;

        int index = nodeIndexMap.get(callerId); 
        
        heap.get(index).setPriorityScore(newPriorityScore);
        
        upHeap(index);
        downHeap(index);
    }
   
}