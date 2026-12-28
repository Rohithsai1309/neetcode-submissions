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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp=new ListNode();
        ListNode h=temp;
        int carry=0;
        while(l1!=null && l2!=null){
            ListNode curr=new ListNode();
            int sum=l1.val+l2.val+carry;
            carry=0;
            if(sum>9){
                sum=sum%10;
                carry=1;
            }
            curr.val=sum;
            temp.next=curr;
            temp=temp.next;
            l1=l1.next;
            l2=l2.next;
        }
        ListNode cont=new ListNode();
        if(l1!=null){
            cont=l1;
        }
        else{
            cont=l2;
        }
        while(cont!=null){
            ListNode curr=new ListNode();
            int sum=cont.val+carry;
            carry=0;
            if(sum>9){
                sum=sum%10;
                carry=1;
            }
            curr.val=sum;
            temp.next=curr;
            temp=temp.next;
            cont=cont.next;
        }
        if(carry!=0){
            ListNode curr=new ListNode(carry);
            temp.next=curr;
        }
    return h.next;
    }
}
