/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode p=head,temp=head;
        for(int i=0;i<n;i++){
            p=p.next;
        }
        while(p!=null){
            p=p.next;
            temp=temp.next;
        }
        ListNode prev=head;
        if(temp==prev){
            head=head.next;
            return head;
        }
        else{
            while(prev.next!=temp){
                prev=prev.next;
            }
            prev.next=temp.next;
        }
        return head;
    }
}
