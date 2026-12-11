class MyCircularQueue {
     int [] arr;
     int n ;
     int front;
     int rear;
     int point;
    public MyCircularQueue(int k) {
        arr = new int[k];
        n = k;
        front = 0; 
        rear = -1;
        point = 0;
    }
    
    public boolean enQueue(int value) {
        if(isFull()){
            return false;
        }
        rear = (rear+1)%n;
      arr[rear]= value;
      point++;
       return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()){
            return false;
        }
      
       front = (front+1)%n;
       point--;
        return true;
    }

    
    public int Front() {
        if(isEmpty()){
            return -1;
        }
        return arr[front];
    }

    
    public int Rear() {
        if(isEmpty()){
            return -1;
        }
        return arr[rear];
    }
    
    public boolean isEmpty() {
        return point==0;
    }
    
    public boolean isFull() {
        return point==n;
    }
}
