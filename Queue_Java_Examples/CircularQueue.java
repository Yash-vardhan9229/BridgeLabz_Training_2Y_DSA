class CircularQueue {
    int arr[] = new int[5];
    int front = -1, rear = -1;

    void enqueue(int x) {
        if ((rear + 1) % 5 == front) {
            System.out.println("Full");
            return;
        }
        if (front == -1) front = 0;
        rear = (rear + 1) % 5;
        arr[rear] = x;
    }

    void dequeue() {
        if (front == -1) {
            System.out.println("Empty");
            return;
        }
        System.out.println(arr[front]);
        if (front == rear) front = rear = -1;
        else front = (front + 1) % 5;
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue();
        q.enqueue(1);
        q.enqueue(2);
        q.dequeue();
    }
}