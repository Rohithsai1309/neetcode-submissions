/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node,Node> map=new HashMap<>();
        Node temp=head,t1=new Node(0),t2=t1,prev=null;
        while(temp!=null){
            Node t=new Node(temp.val);
            map.put(temp,t);
            temp=temp.next;
            if(prev!=null){
                prev.next=t;
                prev=t;
            }
            t1.next=t;
            t1=t1.next;
        }
        for(Node i:map.keySet()){
            Node curr=map.get(i),req=i.random;
            curr.random=map.get(req);
            
        }
        // Node x=t2;
        // while(x!=null){
        //     System.out.print(x.val+" ");
        //     x=x.next;
        // }
    return t2.next;
    }
}
