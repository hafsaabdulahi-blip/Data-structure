import java.util.Queue;
import java.util.LinkedList;

    public class LinkedQueueBasics {
        public static void main(String[] args) {

            Queue<String> queue = new LinkedList<>();

            queue.offer("Farhan");
            queue.offer("Sahra");
            queue.offer("Basra");

            System.out.println("Dequeue: " + queue.poll());

            System.out.println("Front: " + queue.peek());

            // 4. Add Deeqo and Ayaan
            queue.offer("Deeqo");
            queue.offer("Ayaan");

            System.out.println("Size: " + queue.size());

            // 6. Check if queue is empty
            System.out.println("Is Empty: " + queue.isEmpty());


        }
    }

