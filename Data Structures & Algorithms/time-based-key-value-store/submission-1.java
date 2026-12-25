// Rule of thumb: If you store a candidate answer in a res variable and always move low = mid + 1 and high = mid - 1, always use while (low <= high).
//high = mid - 1 pairs with while (low <= high) while high = mid pairs with while (low < high)

class TimeMap {
   // Without static, Java assumes a nested class might want to read variables from the outer TimeMap object—so it secretly injects an extra hidden pointer (this$0) into every single Pair you create.
    private static class Pair {
        int timestamp;
        String value;
        Pair(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }
   // Map<String, TreeMap<Integer, String>> (both are ok)
    Map<String, List<Pair>> map;

    public TimeMap() {
        
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        //{"alice": [(1, "happy"), (3, "sad")], "ben": [(2,"exotic")]}
        // if (!map.containsKey(key)) {
        //     map.put(key, new ArrayList<>());
        // }
        // List<Pair> list = map.get(key);
        // list.add(new Pair(timestamp, value));
        //Instead of 4 line above use below
        map.computeIfAbsent(key,(k)->new ArrayList()).add(new Pair(timestamp,value));
    }

    public String get(String key, int timestamp) {
       List<Pair> list=map.get(key); //[(1, "happy"), (3, "sad")] or []
        if(list==null) return "";


         /***********O(n)****************/

        for(int i=list.size()-1;i>=0;i--){
            if(list.get(i).timestamp<=timestamp){
                return list.get(i).value;
            }
        }
return "";

        /***********O(logn)****************/

        // int low=0, high=list.size()-1;
        // String res="";

        // while(low<=high){
        //     int mid=low+(high-low)/2;

        //     if(list.get(mid).timestamp<=timestamp){
        //         res=list.get(mid).value; // Valid candidate; keep looking right for a closer timestamp
        //         low=mid+1;
        //     }else{
        //         high=mid-1;
        //     }
        // }
        // return res;
    }
}
