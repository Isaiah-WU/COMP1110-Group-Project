package comp1110.group15.queue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for {@link LinkedQueue}.
 */
class LinkedQueueTest {

    private LinkedQueue<Integer> queue;

    @BeforeEach
    void setUp() {
        queue = new LinkedQueue<>();
    }

    // -------------------------------------------------------------------------
    // isEmpty / size
    // -------------------------------------------------------------------------

    @Test
    void newQueueIsEmpty() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void sizeIncreasesOnEnqueue() {
        queue.enqueue(1);
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());

        queue.enqueue(2);
        assertEquals(2, queue.size());
    }

    // -------------------------------------------------------------------------
    // enqueue / dequeue
    // -------------------------------------------------------------------------

    @Test
    void singleEnqueueDequeue() {
        queue.enqueue(42);
        assertEquals(42, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void fifoOrder() {
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
    }

    @Test
    void interleavedEnqueueDequeue() {
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(10, queue.dequeue());

        queue.enqueue(30);
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    // -------------------------------------------------------------------------
    // peek
    // -------------------------------------------------------------------------

    @Test
    void peekDoesNotRemove() {
        queue.enqueue(7);
        assertEquals(7, queue.peek());
        assertEquals(1, queue.size());
        assertEquals(7, queue.dequeue());
    }

    @Test
    void peekReturnsFirstElement() {
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(1, queue.peek());
    }

    // -------------------------------------------------------------------------
    // clear
    // -------------------------------------------------------------------------

    @Test
    void clearEmptiesQueue() {
        queue.enqueue(1);
        queue.enqueue(2);
        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void canEnqueueAfterClear() {
        queue.enqueue(1);
        queue.clear();
        queue.enqueue(99);

        assertEquals(99, queue.dequeue());
    }

    // -------------------------------------------------------------------------
    // Exception paths
    // -------------------------------------------------------------------------

    @Test
    void dequeueOnEmptyThrows() {
        assertThrows(NoSuchElementException.class, () -> queue.dequeue());
    }

    @Test
    void peekOnEmptyThrows() {
        assertThrows(NoSuchElementException.class, () -> queue.peek());
    }

    @Test
    void enqueueNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> queue.enqueue(null));
    }

    // -------------------------------------------------------------------------
    // toString
    // -------------------------------------------------------------------------

    @Test
    void toStringEmptyQueue() {
        assertEquals("LinkedQueue[]", queue.toString());
    }

    @Test
    void toStringNonEmptyQueue() {
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals("LinkedQueue[1, 2]", queue.toString());
    }
}
