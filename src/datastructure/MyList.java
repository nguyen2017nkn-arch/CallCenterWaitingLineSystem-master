/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package datastructure;

/**
 *
 * @author Administrator
 * @param <E>
 */
public interface MyList<E> {
    void add(E item);
    void add(int index, E item);
    E get(int index);
    E remove(int index);
    boolean remove(E item);
    int size();
    boolean isEmpty();
    boolean contains(E item);
    int indexOf(E item);
    void clear();
}
