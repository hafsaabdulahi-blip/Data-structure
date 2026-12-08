import java.util.Queue;
import java.util.LinkedList;
public class Example1 {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.add(5);
        q.add(10);
        q.add(15);

        System.out.println("Queue: " + q);

        System.out.println("Removed: " + q.remove());

        System.out.println("Queue: " + q);

        System.out.println("First: " + q.peek());

        System.out.println("Size: " + q.size());
    }
}