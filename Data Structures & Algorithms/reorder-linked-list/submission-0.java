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
        List<ListNode> node=new ArrayList<>();
        ListNode cur=head;
        while(cur!=null){
            node.add(cur);
            cur=cur.next;
        }
        // System.out.print(list);
        int i=0, j=node.size()-1;
        while(i<j){
            node.get(i).next=node.get(j);
            i++;
            if(i>=j)
            break;
            node.get(j).next=node.get(i);
            j--;
        }
        node.get(i).next=null;
    }
}
