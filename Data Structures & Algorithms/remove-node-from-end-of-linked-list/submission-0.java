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

        ListNode prv=null, cur=head;
        int ct=0;
        while(cur!=null){
            cur=cur.next;
            ct++;
        }
        
        ct=ct-n;
        // 2. Dummy node prevents NullPointerException if head itself is deleted
        ListNode dummy=new ListNode(0,head);
        prv=dummy;
        cur=head;
        for(int i=0;i<ct;i++){
            prv=cur;
            cur=cur.next;
        }
        prv.next=cur.next;
        cur.next=null;

        return dummy.next;

    }
}
