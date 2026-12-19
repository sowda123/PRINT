package queue;

public class circular {
    private printjob[] queue;
    private int front;
    private int size;
    private int capacity;

    public circular() {
        capacity = 4;
        queue = new printjob[capacity];
        front = 0;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getFront() {
        return front;
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }
        return (front + size - 1) % capacity;
    }

    public void enqueue(printjob job) {

        if (job == null) {
            System.out.println("Invalid print job!");
            return;
        }

        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + size) % capacity;

        queue[rear] = job;
        size++;

        System.out.println("Job added: " + job.getJobId());
    }

    public printjob dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        printjob removed = queue[front];

        queue[front] = null;
        front = (front + 1) % capacity;
        size--;

        System.out.println("Job removed: " + removed.getJobId());

        return removed;
    }

    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No print jobs waiting.");
            return;
        }

        System.out.println("\nPRINT JOBS (FIFO)");

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.println(queue[index]);
        }
    }

    public void expandCapacity() {

        int newCapacity = capacity * 2;

        printjob[] newQueue =
                new printjob[newCapacity];

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            newQueue[i] = queue[index];
        }

        queue = newQueue;
        capacity = newCapacity;
        front = 0;

        System.out.println("Capacity expanded to: " + capacity);
    }

}