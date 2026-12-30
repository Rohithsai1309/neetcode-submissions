class Node{
    Node prev;
    Node next;
    int val,key;
    public Node(int key,int val){
        this.prev=null;
        this.next=null;
        this.key=key;
        this.val=val;
    }
}
class LRUCache {
    Node head,tail;
    int cap,len;
    HashMap<Integer,Node> map;
    public LRUCache(int capacity) {
        this.cap=capacity;
        head=new Node(0,0);tail=new Node(0,0);
        len=0;
        head.next=tail;
        tail.prev=head;
        map=new HashMap<>();
    }
    public void add(Node n){
        tail.prev.next=n;
        n.prev=tail.prev;
        n.next=tail;
        tail.prev=n;
    }
    public void remove(Node n){
        n.prev.next=n.next;
        n.next.prev=n.prev;
        n.next=null;
        n.prev=null;
    }

    public int get(int key) {
        // print();
        if(!map.containsKey(key)){
            return -1;
        }
        Node need=map.get(key);
        this.remove(need);
        this.add(need);
        return need.val;
    }
    
    public void put(int key, int value) {
        Node temp=new Node(key,value);
        if(len<cap){
            if(map.containsKey(key)){
                this.remove(map.get(key));
                len--;
            }
            this.add(temp);
            len++;

        }
        else{
            if(map.containsKey(key)){
                this.remove(map.get(key));
            }
            else{
            int k=head.next.key;
            this.remove(map.get(k));
            map.remove(k);
            }
            this.add(temp);
        }
        map.put(key,temp);
        // print();
    }
    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.key+","+temp.val+"  ");
            temp=temp.next;
        }
        System.out.println();
    }
}
