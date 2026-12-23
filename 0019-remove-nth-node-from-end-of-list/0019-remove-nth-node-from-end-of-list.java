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
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode slow=dummy;
        ListNode fast=head;
        if(fast.next==null) return null;
        int size=0;
        while(fast!=null){
            fast=fast.next;
            size++;
        }
        fast=head;
        for(int i=1;i<=size-n;i++){
            fast=fast.next;
            slow=slow.next;
        }
        if(fast.next==null){
            slow.next=null;
            return dummy.next;
        }
        else{
            slow.next=fast.next;
            return dummy.next;
        }
    
    }
}