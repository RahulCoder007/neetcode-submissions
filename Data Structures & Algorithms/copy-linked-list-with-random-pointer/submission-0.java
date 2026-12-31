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
        /*******HashMap Two-Pass (O(n) Time, O(n) Space)*******/

        if(head==null) return null;

        Map<Node, Node> map=new HashMap<>();

        // Pass 1: Create a clone for every node and store in map
        Node cur=head;
        while(cur!=null){
            map.put(cur,new Node(cur.val));
            cur=cur.next;
        }
        // It is printing map in stdout, but because Node does not override toString()
        // System.out.println(map); Java prints each node's class name and memory hashcode (Main$Node@1c3f990f) instead of its .val.
        // for(Map.Entry<Node,Node> entry:map.entrySet()){
        //     System.out.println("Original "+entry.getKey().val+" -> Clone "+ entry.getValue().val);
        // }
        // Pass 2: Wire up next and random pointers using the map
        cur=head;
        while(cur!=null){
            Node clone=map.get(cur);
            clone.next=map.get(cur.next);
            clone.random=map.get(cur.random);
            cur=cur.next;
        }
        return map.get(head);
    }
}
