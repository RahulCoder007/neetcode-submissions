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

        /********iterative*********/
        // if(head==null) return null;
        // ListNode curr=head;
        // ListNode prev=null, frwd=null;
        // while(curr!=null){
        //    frwd=curr.next; // 1. Save the next node before breaking the link
        //    curr.next=prev; // 2. Reverse the current node's pointer
        //    prev=curr; // 3. Move prev one step forward
        //    curr=frwd; // 4. Move curr one step forward
        // }
        // return prev; // prev is now the new head of the reversed list


         /********recursive*********/
        // 1. Base case: empty list or reached the last node
        if(head==null || head.next==null)
         return head;

    // 2. Recursively reverse the rest of the list; newHead stays the original tail
        ListNode newHead= reverseList(head.next);
    // 3. Make the next node point back to the current node
        head.next.next=head;
    // 4. Break the old forward link to prevent a cycle
        head.next=null;
    
        return newHead;

    }
}
