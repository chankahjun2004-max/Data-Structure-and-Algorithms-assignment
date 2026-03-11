package adt;

import java.util.*;
import java.util.function.Predicate;


public interface ListInterface<T> {

    public boolean add(T newData);

    public boolean add(int index, T newData);

    public boolean remove(T existData);

    public void clear();

    public boolean replace(int givenPosition, T newEntry);

    public T getEntry(int givenPosition);

    public boolean contains(T anEntry);

    public int getNumberOfEntries();

    public boolean isEmpty();

    public Iterator<T> getIterator();

    public Object getLastEntry();

    public Object getFirstEntry();

    public boolean addAll(ListInterface<T> listOfEntries);

    public boolean removeAt(int index);

    public int indexOf(T existData);

    public ListInterface<T> subList(int beginIndex, int endIndex);

    public void sortBy(Comparator<T> comparator, boolean isAscending);

    public ListInterface<T> filter(Predicate<T> predicate);

    public int size();
}
