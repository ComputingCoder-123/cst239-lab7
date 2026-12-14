package edu.gcu.cst239.kabwe.elijah.lab7;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * Set implementation backed by a {@link HashSet} that extends {@link AbstractSet}.
 *
 * @param <E> element type
 */
public final class StudentSet<E> extends AbstractSet<E> {
    private final Set<E> internal = new HashSet<>();

    @Override
    public Iterator<E> iterator() {
        return internal.iterator();
    }

    @Override
    public int size() {
        return internal.size();
    }

    @Override
    public boolean add(E element) {
        return internal.add(element);
    }

    @Override
    public boolean remove(Object target) {
        return internal.remove(target);
    }

    @Override
    public boolean contains(Object target) {
        return internal.contains(target);
    }

    @Override
    public void clear() {
        internal.clear();
    }
}
