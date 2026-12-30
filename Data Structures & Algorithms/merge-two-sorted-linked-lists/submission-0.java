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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
       // 1. Dummy node acts as a fixed anchor before the real head
       ListNode dummy= new ListNode(-1); //head pointer
       ListNode tail=dummy; //iterative pointer

       // 2. Compare nodes from both lists and attach the smaller one
       while(list1!=null && list2!=null){
        if(list1.val<=list2.val){
            tail.next=list1;
            list1=list1.next;
        }else{
            tail.next=list2;
            list2=list2.next;
        }
        tail=tail.next; // Advance the merged list's tail
       }

       // 3. Attach whichever list still has remaining nodes (no loop needed!)
       if(list1!=null)
       tail.next=list1;
       if(list2!=null)
       tail.next=list2;
    // 4. Return the actual head (skipping the dummy node)
       return dummy.next;
    }
}