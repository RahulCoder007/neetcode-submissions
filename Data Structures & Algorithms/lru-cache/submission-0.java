class LRUCache {

   private Map<Integer,Integer> map;
   private int capacity;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        // 'true' enables access-order: get() and put() automatically move entries to the end (MRU)
        this.map = new LinkedHashMap<>(capacity,0.75f,true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Integer,Integer> eldest){
            return size()>LRUCache.this.capacity;
            }
        
        };//anonymous class inside LinkedHashMap class
    }
    public int get(int key) {
       
        return map.getOrDefault(key,-1);
        
    }
    
    public void put(int key, int value) {
        
        this.map.put(key,value);
       
        
    }

    // LRUCache lruCache=new LRUCache()
}
