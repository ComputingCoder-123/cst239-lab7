package edu.gcu.cst239.kabwe.elijah.lab7;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/**
 * List implementation backed by an internal {@link ArrayList} that forwards
 * positional operations to demonstrate skeletal {@link AbstractList} behavior.
 *
 * @param <E> element type
 */
public final class ForwardingList<E> extends AbstractList<E> implements RandomAccess {
    private final List<E> internal;

    /**
     * Creates an empty forwarding list.
     */
    public ForwardingList() {
        internal = new ArrayList<>();
    }

    /**
     * Creates a forwarding list initialized with elements from the source collection.
     *
     * @param source initial elements
     */
    public ForwardingList(Collection<? extends E> source) {
        internal = new ArrayList<>(source);
    }

    @Override
    public E get(int index) {
        return internal.get(index);
    }

    @Override
    public int size() {
        return internal.size();
    }

    @Override
    public E set(int index, E element) {
        return internal.set(index, element);
    }

    @Override
    public void add(int index, E element) {
        internal.add(index, element);
        modCount++;
    }

    @Override
    public E remove(int index) {
        E removed = internal.remove(index);
        modCount++;
        return removed;
    }
}
