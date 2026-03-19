package comp1110.group15.queue;

/**
 * A generic queue (FIFO) interface.
 *
 * @param <T> the type of elements held in this queue
 */
public interface Queue<T> {

    /**
     * Adds an element to the back of the queue.
     *
     * @param item the element to enqueue
     */
    void enqueue(T item);

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the element at the front
     * @throws java.util.NoSuchElementException if the queue is empty
     */
    T dequeue();

    /**
     * Returns, without removing, the element at the front of the queue.
     *
     * @return the element at the front
     * @throws java.util.NoSuchElementException if the queue is empty
     */
    T peek();

    /**
     * Returns {@code true} if the queue contains no elements.
     *
     * @return {@code true} if the queue is empty
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the queue.
     *
     * @return the number of elements
     */
    int size();

    /**
     * Removes all elements from the queue.
     */
    void clear();
}
