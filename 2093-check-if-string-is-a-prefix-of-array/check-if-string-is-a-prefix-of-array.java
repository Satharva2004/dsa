class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int i = 0;
        int start = 0;
        int count = 0;

        while (i < n) {
            String currs = words[i];

            int curr = currs.length();
            count += curr;

            if (count > s.length()) return false;

            if (s.substring(start, count).equals(currs)) {
                start = count;
            } else {
                return false;
            }

            if (count == s.length()) return true;

            i++;
        }

        return false;
    }
}