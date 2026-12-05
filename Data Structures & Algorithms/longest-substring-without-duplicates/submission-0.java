class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxCt = 0, l = 0;
        int n = s.length();
        Set<Character> set = new HashSet<>();
        for (int r = 0; r < n; r++) {
            while (set.contains(s.charAt(r))) {
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
            // maxCt = Math.max(set.size(), maxCt);
            // OR
            maxCt = Math.max(r - l + 1, maxCt);
        }

        return maxCt;
    }
}
