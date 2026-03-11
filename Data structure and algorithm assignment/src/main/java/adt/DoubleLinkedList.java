package adt;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.StringJoiner;

public class DoubleLinkedList<T> implements ListInterface<T>, Serializable {

    private Node<T> firstNode;
    private Node<T> lastNode;
    private int numberOfEntries;

    public DoubleLinkedList() {
        firstNode = null;
        lastNode = null;
        numberOfEntries = 0;
    }

    @Override
    public int size() {
        return numberOfEntries;
    }

    private static class Node<T> implements Serializable {
        private T data;
        private Node<T> next;
        private Node<T> prev;

        private Node(T data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private class ListIterator implements Iterator<T>, Serializable {
        private Node<T> currentNode;

        public ListIterator() {
            currentNode = firstNode;
        }

        @Override
        public boolean hasNext() {
            return currentNode != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T data = currentNode.data;
            currentNode = currentNode.next;
            return data;
        }
    }

    private void initializeList(Node<T> node) {
        firstNode = node;
        lastNode = node;
    }

    @Override
    public boolean add(T newData) {
        Objects.requireNonNull(newData, "Data cannot be null");
        Node<T> newNode = new Node<>(newData);
        if (isEmpty()) {
            initializeList(newNode);
        } else {
            lastNode.next = newNode;
            newNode.prev = lastNode;
            lastNode = newNode;
        }
        numberOfEntries++;
        return true;
    }

    @Override
    public boolean add(int index, T newData) {
        Objects.requireNonNull(newData, "Data cannot be null");
        if (index < 0 || index > numberOfEntries) {
            return false;
        }
        Node<T> newNode = new Node<>(newData);
        if (index == 0) {
            if (isEmpty()) {
                initializeList(newNode);
            } else {
                newNode.next = firstNode;
                firstNode.prev = newNode;
                firstNode = newNode;
            }
        } else if (index == numberOfEntries) {
            lastNode.next = newNode;
            newNode.prev = lastNode;
            lastNode = newNode;
        } else {
            Node<T> currentNode = getNodeAt(index);
            newNode.next = currentNode;
            newNode.prev = currentNode.prev;
            currentNode.prev.next = newNode;
            currentNode.prev = newNode;
        }
        numberOfEntries++;
        return true;
    }

    @Override
    public boolean remove(T existData) {
        Objects.requireNonNull(existData, "Data cannot be null");
        Node<T> currentNode = firstNode;
        while (currentNode != null) {
            if (currentNode.data.equals(existData)) {
                removeNode(currentNode);
                return true;
            }
            currentNode = currentNode.next;
        }
        return false;
    }

    private void removeNode(Node<T> node) {
        if (node == firstNode) {
            firstNode = firstNode.next;
            if (firstNode != null) {
                firstNode.prev = null;
            } else {
                lastNode = null;
            }
        } else if (node == lastNode) {
            lastNode = lastNode.prev;
            if (lastNode != null) {
                lastNode.next = null;
            } else {
                firstNode = null;
            }
        } else {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        numberOfEntries--;
    }

    @Override
    public boolean removeAt(int index) {
        if (index < 0 || index >= numberOfEntries) {
            return false;
        }
        Node<T> currentNode = getNodeAt(index);
        removeNode(currentNode);
        return true;
    }

    @Override
    public void clear() {
        firstNode = null;
        lastNode = null;
        numberOfEntries = 0;
    }

    @Override
    public boolean replace(int index, T newData) {
        Objects.requireNonNull(newData, "Data cannot be null");
        if (index < 0 || index >= numberOfEntries) {
            return false;
        }
        Node<T> currentNode = getNodeAt(index);
        currentNode.data = newData;
        return true;
    }

    @Override
    public T getEntry(int index) {
        if (index < 0 || index >= numberOfEntries) {
            return null;
        }
        return getNodeAt(index).data;
    }

    @Override
    public boolean contains(T existData) {
        Node<T> currentNode = firstNode;
        while (currentNode != null) {
            if (currentNode.data.equals(existData)) {
                return true;
            }
            currentNode = currentNode.next;
        }
        return false;
    }

    @Override
    public int getNumberOfEntries() {
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public int indexOf(T existData) {
        Node<T> currentNode = firstNode;
        int index = 0;
        while (currentNode != null) {
            if (currentNode.data.equals(existData)) {
                return index;
            }
            currentNode = currentNode.next;
            index++;
        }
        return -1;
    }

    @Override
    public boolean addAll(ListInterface<T> listOfEntries) {
        Iterator<T> iterator = listOfEntries.getIterator();
        while (iterator.hasNext()) {
            add(iterator.next());
        }
        return true;
    }

    @Override
    public T getFirstEntry() {
        if (isEmpty()) {
            return null;
        }
        return firstNode.data;
    }

    @Override
    public T getLastEntry() {
        if (isEmpty()) {
            return null;
        }
        return lastNode.data;
    }

    @Override
    public ListInterface<T> subList(int beginIndex, int endIndex) {
        if (beginIndex < 0 || endIndex > numberOfEntries || beginIndex >= endIndex) {
            return null;
        }
        DoubleLinkedList<T> sublist = new DoubleLinkedList<>();
        Node<T> currentNode = getNodeAt(beginIndex);
        for (int i = beginIndex; i < endIndex; i++) {
            sublist.add(currentNode.data);
            currentNode = currentNode.next;
        }
        return sublist;
    }

    @Override
    public void sortBy(Comparator<T> comparator, boolean isAscending) {
        if (numberOfEntries < 2) {
            return;
        }
        firstNode = mergeSort(firstNode, comparator, isAscending);
        lastNode = firstNode;
        while (lastNode.next != null) {
            lastNode = lastNode.next;
        }
    }

    private Node<T> mergeSort(Node<T> head, Comparator<T> comparator, boolean isAscending) {
        if (head == null || head.next == null) {
            return head;
        }
        Node<T> middle = getMiddle(head);
        Node<T> nextOfMiddle = middle.next;
        middle.next = null;

        Node<T> left = mergeSort(head, comparator, isAscending);
        Node<T> right = mergeSort(nextOfMiddle, comparator, isAscending);

        return sortedMerge(left, right, comparator, isAscending);
    }

    private Node<T> sortedMerge(Node<T> left, Node<T> right, Comparator<T> comparator, boolean isAscending) {
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        if (isAscending ? comparator.compare(left.data, right.data) <= 0 : comparator.compare(left.data, right.data) >= 0) {
            left.next = sortedMerge(left.next, right, comparator, isAscending);
            left.next.prev = left;
            left.prev = null;
            return left;
        } else {
            right.next = sortedMerge(left, right.next, comparator, isAscending);
            right.next.prev = right;
            right.prev = null;
            return right;
        }
    }

    private Node<T> getMiddle(Node<T> head) {
        if (head == null) {
            return head;
        }
        Node<T> slow = head;
        Node<T> fast = head.next;
        while (fast != null) {
            fast = fast.next;
            if (fast != null) {
                slow = slow.next;
                fast = fast.next;
            }
        }
        return slow;
    }

    @Override
    public ListInterface<T> filter(Predicate<T> predicate) {
        DoubleLinkedList<T> filteredList = new DoubleLinkedList<>();
        for (Node<T> currentNode = firstNode; currentNode != null; currentNode = currentNode.next) {
            if (predicate.test(currentNode.data)) {
                filteredList.add(currentNode.data);
            }
        }
        return filteredList;
    }

    @Override
    public Iterator<T> getIterator() {
        return new ListIterator();
    }

    private Node<T> getNodeAt(int index) {
        if (index < 0 || index >= numberOfEntries) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        Node<T> currentNode;
        if (index < numberOfEntries / 2) {
            currentNode = firstNode;
            for (int i = 0; i < index; i++) {
                currentNode = currentNode.next;
            }
        } else {
            currentNode = lastNode;
            for (int i = numberOfEntries - 1; i > index; i--) {
                currentNode = currentNode.prev;
            }
        }
        return currentNode;
    }

    @Override
    public String toString() {
        StringJoiner joiner = new StringJoiner(", ");
        Node<T> current = firstNode;
        while (current != null) {
            joiner.add(current.data.toString());
            current = current.next;
        }
        return "[" + joiner.toString() + "]";
    }
}