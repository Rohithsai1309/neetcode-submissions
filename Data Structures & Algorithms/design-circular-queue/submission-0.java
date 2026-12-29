class Node{
    int val;
    Node next;
    public Node(int val){
        this.val=val;
        this.next=null;
    }
}
class MyCircularQueue {
    Node head,tail;
    int len,maxlen;
    public MyCircularQueue(int k) {
        head=null;tail=null;
        len=0;maxlen=k;
    }
    
    public boolean enQueue(int value) {
        Node curr=new Node(value);
        if(head == null && tail == null && len<maxlen){
            head=curr;
            tail=curr;
            len++;
            return true;
        }
        else if(len<maxlen){
            tail.next=curr;
            len++;
            tail=curr;
            return true;
        }
        else{
            return false;
        }
    }
    
    public boolean deQueue() {
        if(len==0)return false;
        if(len==1){
            head=null;tail=null;
        }
        else{
            head=head.next;
        }
        len--;
    return true;
    }
    
    public int Front() {
        if(len==0)return -1;
        return head.val;
    }
    
    public int Rear() {
        if(len==0)return -1;
        return tail.val;
    }
    
    public boolean isEmpty() {
        if(len==0)return true;
        return false;
    }
    
    public boolean isFull() {
        if(len==maxlen)return true;
        return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(maxlen);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */