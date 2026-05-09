package design_patterns.behavioral.iterator.inventory_iterator;

public interface MyIterator<T> {
    boolean hasNext();

    T next();
}
