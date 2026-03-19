package comp1110.group15.queue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * A generic priority queue that dequeues elements according to a
 * {@link Comparator}: the element with the <em>lowest</em> comparator value is
 * served first (min-heap ordering).
 *
 * <p>Use {@code Comparator.reverseOrder()} for max-heap behaviour.
 *
 * @param <T> the type of elements held in this queue
 */
public class PriorityQueue<T> implements Queue<T> {

    private final List<T> heap;
    private final Comparator<T> comparator;

    /**
     * Constructs an empty PriorityQueue with the given comparator.
     *
     * @param comparator determines element ordering; the element with the
     *                   lowest value is dequeued first
     */
    public PriorityQueue(Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator must not be null");
        }
        this.comparator = comparator;
        this.heap = new ArrayList<>();
    }

    /**
     * {@inheritDoc}
     * Elements are inserted according to the heap property.
     */
    @Override
    public void enqueue(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot enqueue null item");
        }
        heap.add(item);
        siftUp(heap.size() - 1);
    }

    /**
     * {@inheritDoc}
     * Returns the highest-priority element (lowest comparator value).
     */
    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        T top = heap.get(0);
        int last = heap.size() - 1;
        heap.set(0, heap.get(last));
        heap.remove(last);
        if (!heap.isEmpty()) {
            siftDown(0);
        }
        return top;
    }

    /**
     * {@inheritDoc}
     * Returns the highest-priority element without removing it.
     */
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return heap.get(0);
    }

    /** {@inheritDoc} */
    @Override
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    /** {@inheritDoc} */
    @Override
    public int size() {
        return heap.size();
    }

    /** {@inheritDoc} */
    @Override
    public void clear() {
        heap.clear();
    }

    // -------------------------------------------------------------------------
    // Heap helpers
    // -------------------------------------------------------------------------

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (comparator.compare(heap.get(index), heap.get(parent)) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int size = heap.size();
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && comparator.compare(heap.get(left), heap.get(smallest)) < 0) {
                smallest = left;
            }
            if (right < size && comparator.compare(heap.get(right), heap.get(smallest)) < 0) {
                smallest = right;
            }
            if (smallest == index) {
                break;
            }
            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    /**
     * Returns a string representation of the queue (heap order, not sorted).
     */
    @Override
    public String toString() {
        return "PriorityQueue" + heap.toString();
    }
}
