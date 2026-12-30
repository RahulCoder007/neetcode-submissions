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
    public void reorderList(ListNode head) {
        /*********O(n) space********/
        // List<ListNode> node=new ArrayList<>();
        // ListNode cur=head;
        // while(cur!=null){
        //     node.add(cur);
        //     cur=cur.next;
        // }
        // // node=>[(2,nxt),(4,next),(6,nxt),(8,nxt)]
        // int i=0, j=node.size()-1;
        // while(i<j){
        //     node.get(i).next=node.get(j);
        //     i++;
        //     if(i>=j)
        //     break;
        //     node.get(j).next=node.get(i);
        //     j--;
        // }
        // node.get(i).next=null;

        /*********O(1) space********/

    // 1. Find the middle (slow stops at the end of the first half)
        ListNode slow=head, fast=head.next;
        
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        // 2. Split the list and reverse the second half

        ListNode second=slow.next;
        slow.next=null; // CRITICAL: breaks the link between first and second halves
        ListNode prev=null, frwd=null;
        
        while(second!=null){
            frwd=second.next;
            second.next=prev;
            prev=second;
            second=frwd;
        }
        //prev hold the begining of the rev list

        // 3. Merge the two halves alternately
       
        ListNode first=head;
        second=prev; // prev is now the head of the reversed second half

        while(second!=null){
            ListNode tmp1=first.next, tmp2=second.next;
            
            first.next=second;
            second.next=tmp1;

            first=tmp1; //move first to (Original)next
            second=tmp2;//move second to (Original)next
        }
        
    }
}
