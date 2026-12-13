class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty() || s.length()<t.length()) return "";
        Map<Character, Integer> countT=new HashMap<>();
        for(int i=0;i<t.length();i++){
            countT.put(t.charAt(i),countT.getOrDefault(t.charAt(i),0)+1);
        }
        int[] res={-1,-1}; //startIndex, EndIndex
        int resLen=Integer.MAX_VALUE; //substring Length

        int need=countT.size();
        int have=0, l=0;
        Map<Character, Integer> window=new HashMap<>();

        for(int r=0;r<s.length();r++){
            char c=s.charAt(r);
            window.put(c,window.getOrDefault(c,0)+1);

            if(countT.containsKey(c) && window.get(c).equals(countT.get(c)))
            have++;

            while(have==need){
                int len=r-l+1;
                if(len<resLen){
                    resLen=len;
                    res[0]=l;
                    res[1]=r;
                }
                //check if other shorter substring present
                char lc=s.charAt(l);
                window.put(lc,window.get(lc)-1);
                if(countT.containsKey(lc) && window.get(lc)<countT.get(lc)){
                    have--;
                }
                l++;
            }
        }

        return resLen==Integer.MAX_VALUE? "": s.substring(res[0],res[1]+1);
    }
}
