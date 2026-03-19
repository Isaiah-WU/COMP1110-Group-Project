package comp1110.group15.queue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for {@link PriorityQueue}.
 */
class PriorityQueueTest {

    private PriorityQueue<Integer> minQueue;
    private PriorityQueue<Integer> maxQueue;

    @BeforeEach
    void setUp() {
        minQueue = new PriorityQueue<Integer>(Comparator.naturalOrder());
        maxQueue = new PriorityQueue<Integer>(Comparator.reverseOrder());
    }

    // -------------------------------------------------------------------------
    // isEmpty / size
    // -------------------------------------------------------------------------

    @Test
    void newQueueIsEmpty() {
        assertTrue(minQueue.isEmpty());
        assertEquals(0, minQueue.size());
    }

    @Test
    void sizeIncreasesOnEnqueue() {
        minQueue.enqueue(5);
        assertFalse(minQueue.isEmpty());
        assertEquals(1, minQueue.size());
    }

    // -------------------------------------------------------------------------
    // Min-heap ordering
    // -------------------------------------------------------------------------

    @Test
    void minQueueDequeuesInAscendingOrder() {
        minQueue.enqueue(5);
        minQueue.enqueue(1);
        minQueue.enqueue(3);

        assertEquals(1, minQueue.dequeue());
        assertEquals(3, minQueue.dequeue());
        assertEquals(5, minQueue.dequeue());
    }

    @Test
    void minQueuePeekReturnsMinimum() {
        minQueue.enqueue(10);
        minQueue.enqueue(2);
        minQueue.enqueue(7);

        assertEquals(2, minQueue.peek());
        assertEquals(3, minQueue.size());
    }

    // -------------------------------------------------------------------------
    // Max-heap ordering
    // -------------------------------------------------------------------------

    @Test
    void maxQueueDequeuesInDescendingOrder() {
        maxQueue.enqueue(5);
        maxQueue.enqueue(1);
        maxQueue.enqueue(3);

        assertEquals(5, maxQueue.dequeue());
        assertEquals(3, maxQueue.dequeue());
        assertEquals(1, maxQueue.dequeue());
    }

    @Test
    void maxQueuePeekReturnsMaximum() {
        maxQueue.enqueue(4);
        maxQueue.enqueue(9);
        maxQueue.enqueue(2);

        assertEquals(9, maxQueue.peek());
    }

    // -------------------------------------------------------------------------
    // Single element
    // -------------------------------------------------------------------------

    @Test
    void singleElementEnqueueDequeue() {
        minQueue.enqueue(42);
        assertEquals(42, minQueue.dequeue());
        assertTrue(minQueue.isEmpty());
    }

    // -------------------------------------------------------------------------
    // clear
    // -------------------------------------------------------------------------

    @Test
    void clearEmptiesQueue() {
        minQueue.enqueue(1);
        minQueue.enqueue(2);
        minQueue.clear();

        assertTrue(minQueue.isEmpty());
        assertEquals(0, minQueue.size());
    }

    @Test
    void canEnqueueAfterClear() {
        minQueue.enqueue(1);
        minQueue.clear();
        minQueue.enqueue(99);

        assertEquals(99, minQueue.dequeue());
    }

    // -------------------------------------------------------------------------
    // Exception paths
    // -------------------------------------------------------------------------

    @Test
    void dequeueOnEmptyThrows() {
        assertThrows(NoSuchElementException.class, () -> minQueue.dequeue());
    }

    @Test
    void peekOnEmptyThrows() {
        assertThrows(NoSuchElementException.class, () -> minQueue.peek());
    }

    @Test
    void enqueueNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> minQueue.enqueue(null));
    }

    @Test
    void nullComparatorThrows() {
        assertThrows(IllegalArgumentException.class, () -> new PriorityQueue<>(null));
    }

    // -------------------------------------------------------------------------
    // String queue
    // -------------------------------------------------------------------------

    @Test
    void worksWithStringComparator() {
        PriorityQueue<String> strQueue = new PriorityQueue<String>(Comparator.naturalOrder());
        strQueue.enqueue("banana");
        strQueue.enqueue("apple");
        strQueue.enqueue("cherry");

        assertEquals("apple", strQueue.dequeue());
        assertEquals("banana", strQueue.dequeue());
        assertEquals("cherry", strQueue.dequeue());
    }
}
