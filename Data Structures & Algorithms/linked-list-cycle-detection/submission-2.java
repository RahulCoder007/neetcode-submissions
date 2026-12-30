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
    public boolean hasCycle(ListNode head) {

        /*********O(n) space********/
        Set<ListNode> seen=new HashSet<>();
        ListNode curr=head;

        while(curr!=null){
            if(seen.contains(curr))
            return true;
            seen.add(curr);
            curr=curr.next;
        }
        return false;



        /*********O(1) space********/
        // ListNode slow=head;
        // ListNode fast=head;

// A NullPointerException only happens when you try to access .next on null itself (null.next). Because fast.next (2) is a real node, reading 2.next just hands back null.
        // while(fast!=null && fast.next!=null){
        //     slow=slow.next;
        //     fast=fast.next.next;

        //     if(slow==fast)
        //     return true;

        // }

        // return false;

    }
}
