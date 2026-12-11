class MyCircularDeque {
    ArrayDeque<Integer> dq ;
    int point;
    int n ;
    public MyCircularDeque(int k) {
        dq = new  ArrayDeque();
        point=0;
        n = k;
    }
    
    public boolean insertFront(int value) {
        if(isFull()){
            return false;
        }
        dq.addFirst(value);
        point++;
        return  true;
    }
    
    public boolean insertLast(int value) {
        if(isFull()){
            return  false;

        }
        dq.addLast(value);
        point++;
        return  true;
    }
    
    public boolean deleteFront() {
      if(isEmpty()){
        return false;
      }
      dq.pollFirst();
      point--;
      return true;
    }
    
    public boolean deleteLast() {
        if(isEmpty()){
            return false;
        }
        dq.pollLast();
        point--;
        return true;
    }
    
    public int getFront() {
        if(isEmpty()) return -1;
        return dq.getFirst();
    }
    
    public int getRear() {
        if(isEmpty()) return -1;
        return dq.getLast();
    }
    
    public boolean isEmpty() {
     return point==0;   
    }
    
    public boolean isFull() {
        return point==n;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */