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
        /*********two pass*********/

        // ListNode prv=null, cur=head;
        // // 1. Count total nodes
        // int ct=0;
        // while(cur!=null){
        //     cur=cur.next;
        //     ct++;
        // }
        
        // ct=ct-n;
        // // 2. Dummy node prevents NullPointerException if head itself is deleted
        // ListNode dummy=new ListNode(0,head);
        // prv=dummy;
        // cur=head;
        // for(int i=0;i<ct;i++){
        //     prv=cur;
        //     cur=cur.next;
        // }
        // prv.next=cur.next;
        // cur.next=null;

        // return dummy.next;

        /*********one pass*********/

     // 1. Dummy node handles deleting the head node cleanly
     ListNode dummy = new ListNode(0,head);
     ListNode slow=dummy, fast=dummy;

// 2. Advance fast by n + 1 steps so there is a gap of n nodes between slow and fast
    for(int i=0;i<=n;i++)
    fast=fast.next;

    while(fast!=null){
        slow=slow.next;
        fast=fast.next;
    }
    slow.next=slow.next.next;

    return dummy.next;

    }
}
