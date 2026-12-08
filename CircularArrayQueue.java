public class CircularArrayQueue<T> {

    private T[] queue;
    private int front;
    private int rear;
    private int count;
    private int capacity;

    @SuppressWarnings("unchecked")
    public CircularArrayQueue(int capacity) {
        this.capacity = capacity;
        queue = (T[]) new Object[capacity];
        front = 0;
        rear = 0;
        count = 0;
    }

    public void enqueue(T item) {
        if (count == capacity) {
            System.out.println("Queue is full");
            return;
        }

        queue[rear] = item;
        rear = (rear + 1) % capacity;
        count++;
    }

    public T dequeue() {
        if (count == 0) {
            throw new IllegalStateException("Queue is empty");
        }

        T item = queue[front];
        queue[front] = null;
        front = (front + 1) % capacity;
        count--;

        return item;
    }

    public void printQueue() {
        for (int i = 0; i < count; i++) {
            System.out.print(queue[(front + i) % capacity] + " ");
        }
        System.out.println();
    }

    public int size() {
        return count;
    }
}