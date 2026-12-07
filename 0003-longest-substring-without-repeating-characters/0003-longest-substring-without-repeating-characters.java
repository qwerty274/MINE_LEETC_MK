class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0, start = 0;
        Set<Character> window = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            while (window.contains(c)) {
                window.remove(s.charAt(start));  // need charAt(start)!
                start++;
            }

            window.add(c);
            res = Math.max(res, i - start + 1);
        }
        return res;
    }
}