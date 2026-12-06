class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length();
        int n2=s2.length();
        if(n1>n2) return false;
        //sort strings and then check
        /**************O(n2)*******************/
        // char[] ch1=s1.toCharArray();
        // Arrays.sort(ch1);
        // String s3= new String(ch1);       
        // // return s4.contains(s3); //s1 = "abc", s2 = "lecaabee" fails check by length
        // for(int i=0;i<=n2-n1;i++){
        //     char[] ch2=s2.substring(i,i+n1).toCharArray();
        //     Arrays.sort(ch2);
        //     if(s3.equals(new String(ch2)))
        //     return true;
        // }
        // return false;
        //Basically checking anagram in a string for that length
        /**************O(n)*******************/

        int[] ct1=new int[26];
        int[] ct2=new int[26];

        for(int i=0;i<n1;i++){
            ct1[s1.charAt(i)-'a']++;
            ct2[s2.charAt(i)-'a']++;

        }
        if(Arrays.equals(ct1,ct2))
        return true;
        //traversing s2 each char one at a time
        for(int i=n1;i<n2;i++){
            ct2[s2.charAt(i)-'a']++; /// Add new right char
            ct2[s2.charAt(i-n1)-'a']--; //// Remove old left char

            if(Arrays.equals(ct1,ct2))
            return true;
        }
        return false;

    }
}
