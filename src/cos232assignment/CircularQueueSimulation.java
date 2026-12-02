import java.util.Random;

/**
 * COS 232 - Assignment 1
 * Circular queue (size 12) simulation for a computer bureau processing bank jobs.
 *
 * - First 5 jobs are inserted into the queue.
 * - Then a random number (0 to 1) is generated and multiplied by 10.
 *     > 1  -> insert a new job
 *     <= 1 -> delete a job
 * - Repeats until the queue is full or empty.
 */
public class CircularQueueSimulation {

    // ---------- Circular Queue ----------
    static class CircularQueue {
        private final int[] data;
        private final int capacity;
        private int front;  // index of the first element
        private int rear;   // index of the last element
        private int count;  // number of elements currently stored

        CircularQueue(int capacity) {
            this.capacity = capacity;
            this.data = new int[capacity];
            this.front = 0;
            this.rear = -1;
            this.count = 0;
        }

        boolean isFull()  { return count == capacity; }
        boolean isEmpty() { return count == 0; }

        // Returns false if the queue is full
        boolean enqueue(int item) {
            if (isFull()) {
                return false;
            }
            rear = (rear + 1) % capacity;
            data[rear] = item;
            count++;
            return true;
        }

        // Returns the removed item; caller must check isEmpty() first
        int dequeue() {
            int item = data[front];
            front = (front + 1) % capacity;
            count--;
            return item;
        }

        int size() { return count; }

        void display() {
            if (isEmpty()) {
                System.out.println("   Queue contents: [empty]");
                return;
            }
            StringBuilder sb = new StringBuilder("   Queue contents: [");
            for (int i = 0; i < count; i++) {
                sb.append(data[(front + i) % capacity]);
                if (i < count - 1) sb.append(", ");
            }
            sb.append("]  (size = ").append(count).append("/").append(capacity).append(")");
            System.out.println(sb);
        }
    }

    // ---------- Main Simulation ----------
    public static void main(String[] args) {
        final int QUEUE_SIZE = 12;
        CircularQueue queue = new CircularQueue(QUEUE_SIZE);
        Random random = new Random();
        int jobNumber = 1;
        int step = 0;

        System.out.println("=== Initial insertion of 5 jobs ===");
        for (int i = 0; i < 5; i++) {
            queue.enqueue(jobNumber);
            System.out.println("INSERTED  Job " + jobNumber);
            jobNumber++;
        }
        queue.display();

        System.out.println("\n=== Random simulation ===");
        while (true) {
            step++;
            double raw = random.nextDouble();          // raw random number (0 to 1)
            double value = raw * 10;                   // random number x 10
            System.out.printf("%nStep %d: generated number = %.4f, multiplied by 10 = %.4f%n",
                    step, raw, value);

            if (value > 1) {
                // Insert
                if (queue.isFull()) {
                    System.out.println("   QUEUE FULL signalled. Stopping.");
                    break;
                }
                queue.enqueue(jobNumber);
                System.out.println("   INSERTED  Job " + jobNumber);
                jobNumber++;
            } else {
                // Delete
                if (queue.isEmpty()) {
                    System.out.println("   QUEUE EMPTY signalled. Stopping.");
                    break;
                }
                int removed = queue.dequeue();
                System.out.println("   DELETED   Job " + removed);
            }
            queue.display();

            // Stop as soon as the queue becomes full or empty after an operation
            if (queue.isFull()) {
                System.out.println("\nQUEUE FULL signalled. Simulation ended.");
                break;
            }
            if (queue.isEmpty()) {
                System.out.println("\nQUEUE EMPTY signalled. Simulation ended.");
                break;
            }
        }
    }
}