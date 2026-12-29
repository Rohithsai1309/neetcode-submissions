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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left==right)return head;
        ListNode rev1=null,rev2=null,temp=head,curr=null,l=null,r=null,prev=null,poi=null;
        int p=1;
        while(temp!=null){
            if(p+1==left)rev1=temp;
            if(p-1==right)rev2=temp;
            if(p==left)l=temp;
            if(p==right)r=temp;
            if(left==1){
                rev1=null;
                l=head;
            }
            temp=temp.next;
            p++;
        }
        temp=l;
        while(temp!=rev2){
            poi=temp.next;
            temp.next=prev;
            prev=temp;
            temp=poi;
        }
        if(left==1){
            head=prev;
            l.next=rev2;
        }
        else{
            l.next=rev2;
            rev1.next=r;
        }
        // System.out.println(rev1.val+" "+rev2.val);
    return head;
    }
    
}