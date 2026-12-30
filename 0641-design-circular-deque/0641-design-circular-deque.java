class MyCircularDeque {
    int[] arr;
    int front, size, rear, capacity;
    public MyCircularDeque(int k) {
        arr = new int[k];
        front = 0;
        rear = -1;
        size = 0;
        capacity = k;
    }
    public boolean insertFront(int value) {
        if (isFull()) return false;
        if (isEmpty()) {
            front = rear = 0;
        } else {
            front = (front - 1 + capacity) % capacity;
        }
        arr[front] = value;
        size++;
        return true;
    }
    public boolean insertLast(int value) {
        if (isFull()) return false;
        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }
        arr[rear] = value;
        size++;
        return true;
    }
    public boolean deleteFront() {
        if (isEmpty()) return false;
        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
    size--;
        return true;
    }
    public boolean deleteLast() {
        if (isEmpty()) return false;
        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            rear = (rear - 1 + capacity) % capacity;
        }
        size--;
        return true;
    }
    public int getFront() {
        return isEmpty() ? -1 : arr[front];
    }
    public int getRear() {
        return isEmpty() ? -1 : arr[rear];
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isFull() {
        return size == capacity;
    }
}
