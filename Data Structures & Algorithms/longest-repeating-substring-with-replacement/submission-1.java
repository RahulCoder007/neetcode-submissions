class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        Map<Character, Integer> count =new HashMap<>(26);
        //window.len-count[char]<=k
        int res=0, l=0, maxCt=0;
        for(int r=0;r<n;r++){
            count.put(s.charAt(r),count.getOrDefault(s.charAt(r),0)+1);
             maxCt=Collections.max(count.values());//scan all values to get maxCt
            // int wLen=r-l+1; //wlen get stale value inside while loop->infinity
            //choose max count value A=3 B=1
            // maxCt=Math.max(maxCt,count.get(s.charAt(r))); //"AAAB" with k = 1
            // if(wLen-count.get(s.charAt(r))<=k){
            // if(wLen-maxCt<=k){
                
            //     res=Math.max(res,wLen);
            // }else{
                
            //     count.put(s.charAt(l),count.get(s.charAt(l))-1);
            //     l++;
            //     wLen=r-l+1;
            //     res=Math.max(res,wLen);
            // }
        while((r-l+1)-maxCt>k){
            count.put(s.charAt(l),count.get(s.charAt(l))-1);
            l++;
            // Recalculate true maxFreq after shrinking
            maxCt=Collections.max(count.values());
        }
       
           res=Math.max(res,r-l+1); 
        }
        return res;
    }
}
