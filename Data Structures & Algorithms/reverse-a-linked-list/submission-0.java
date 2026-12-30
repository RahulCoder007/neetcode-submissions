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
    public ListNode reverseList(ListNode head) {
        // a->b->c. ====> c->b->a
        if(head==null) return null;
        ListNode curr=head;
        ListNode prev=null, frwd=null;
        while(curr!=null){
           frwd=curr.next; // 1. Save the next node before breaking the link
           curr.next=prev; // 2. Reverse the current node's pointer
           prev=curr; // 3. Move prev one step forward
           curr=frwd; // 4. Move curr one step forward
        }
        return prev; // prev is now the new head of the reversed list
    }
}
