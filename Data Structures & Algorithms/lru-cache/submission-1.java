class LRUCache {


/**************Built-In Data Structure*******************/

    // Each LRUCache instance (cache1 vs. cache2) has its own separate this.map and this.capacity, so two caches never mix up their data.

//    private Map<Integer,Integer> map;
//    private int capacity;

    // public LRUCache(int capacity) {
    //     this.capacity=capacity;
    //     // 'true' enables access-order: get() and put() automatically move entries to the end (MRU)
    //     this.map = new LinkedHashMap<>(capacity,0.75f,true){

    //     @Override //overriding pre-defined method of parent LinkedHashMap class
    //     protected boolean removeEldestEntry(Map.Entry<Integer,Integer> eldest){
    //         return size()>LRUCache.this.capacity;
    //         }
        
    //     }; //new LinkedHashMap<>(...) { ... }, you are creating an anonymous subclass of LinkedHashMap
    // }
    // public int get(int key) {
       
    //     return map.getOrDefault(key,-1);
        
    // }
    
    // public void put(int key, int value) {
        
    //     this.map.put(key,value);
       
        
    // }


/**************Doubly Linked List*******************/
    // 1. Doubly Linked List Node storing both key and value
    private static class Node{
        int key, val;
        Node prv, nxt;

        Node(int k, int v){
            this.key=k;
            this.val=v;
      /**** this.prv=null;// optional (Java already initializes object fields to null)
            this.nxt=null;// optional  *****/

        }

    }
    private int capacity;
    private Map<Integer, Node> map;
    private Node head;// Dummy MRU boundary
    private Node tail;// Dummy LRU boundary

     public LRUCache(int capacity) {
        this.capacity=capacity;
        this.map=new HashMap<>();
        this.head=new Node(0,0);
        this.tail=new Node(0,0);
        //create links b/w head-tail as new node will be inserted in-between them
        head.nxt=tail;
        tail.prv=head;
       
    }
    public int get(int key) {
       
       if(!map.containsKey(key))
       return -1;

       Node node=map.get(key);
       // Move accessed node to the front (Most Recently Used)
       remove(node);
       insertAtFront(node);
       return node.val;
        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            // Update existing key's value and move it to the front
            Node node=map.get(key);
            node.val=value;
            remove(node);
            insertAtFront(node);
        }else{
            // Evict Least Recently Used node if at full capacity
            if(map.size()==capacity){
                Node lru=tail.prv;
                remove(lru);
                map.remove(lru.key);// Why Node must store 'key'!
            }
            Node newNode= new Node(key,value);
            insertAtFront(newNode);
            map.put(key,newNode);
            
        }    
    }

    // Helper 1: Unlink an already existing node from its current position in O(1)
    private void remove(Node node){
        node.prv.nxt=node.nxt;
        node.nxt.prv=node.prv;
    }

    // Helper 2: Insert a node right after dummy head (MRU position) in O(1)
    private void insertAtFront(Node node){
        node.nxt=head.nxt;
        node.prv=head;
        head.nxt.prv=node;
        head.nxt=node;

    }

}
