class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length();
        int n2=s2.length();
        if(n1>n2) return false;
        //sort strings and then check

        char[] ch1=s1.toCharArray();
        Arrays.sort(ch1);
        String s3= new String(ch1);
        // char[] ch2=s2.toCharArray();
        // Arrays.sort(ch2);
       
        // String s4=new String(ch2);
       
        // return s4.contains(s3); //s1 = "abc", s2 = "lecaabee" fails check by length
        for(int i=0;i<=n2-n1;i++){
            char[] ch2=s2.substring(i,i+n1).toCharArray();
            Arrays.sort(ch2);
            if(s3.equals(new String(ch2)))
            return true;
        }
        return false;

    }
}
