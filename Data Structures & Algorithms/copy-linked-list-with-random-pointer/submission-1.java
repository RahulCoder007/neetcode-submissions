/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        if(head==null) return null;

        /*******HashMap Two-Pass (O(n) Time, O(n) Space)*******/
        // Map<Node, Node> map=new HashMap<>();

        // // Pass 1: Create a clone for every node and store in map
        // Node cur=head;
        // while(cur!=null){
        //     map.put(cur,new Node(cur.val));
        //     cur=cur.next;
        // }
        // // It is printing map in stdout, but because Node does not override toString()
        // // System.out.println(map); Java prints each node's class name and memory hashcode (Main$Node@1c3f990f) instead of its .val.
        // // for(Map.Entry<Node,Node> entry:map.entrySet()){
        // //     System.out.println("Original "+entry.getKey().val+" -> Clone "+ entry.getValue().val);
        // // }
        // // Pass 2: Wire up next and random pointers using the map
        // cur=head;
        // while(cur!=null){
        //     Node clone=map.get(cur);
        //     clone.next=map.get(cur.next);
        //     clone.random=map.get(cur.random);
        //     cur=cur.next;
        // }
        // return map.get(head);


        /*******Interweaving Nodes (O(n) Time, O(1) Extra Space)*******/

        // Pass 1: Create cloned nodes and weave them right after each original node
        // Original: 7 -> 13 -> 11
        // After:    7 -> 7' -> 13 -> 13' -> 11 -> 11'
        Node cur=head;
        while(cur!=null){
            Node clone = new Node(cur.val);
            clone.next=cur.next;
            cur.next=clone;
            cur=clone.next;
        }
        // Pass 2: Assign random pointers for the cloned nodes
        cur=head;
        while(cur!=null){
            if(cur.random!=null){
                cur.next.random=cur.random.next;
            }
            cur=cur.next.next;// jump over the clone to the next original node
        }

        // Pass 3: Separate the interwoven list back into original and cloned lists
        Node dummy=new Node(0);
        Node tail=dummy;
        cur=head;
        // 7 -> 7' -> 13 -> 13' -> 11 -> 11'
        while(cur!=null){
            Node copy=cur.next;
            cur.next=copy.next; // restore original list's .next pointer
            tail.next=copy;
            cur=cur.next;
            tail=tail.next;
        }
        return dummy.next;
    }
}
