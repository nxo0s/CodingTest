class Solution {
    public int solution(String t, String p) {
        int count = 0;
        int length = p.length();

        for (int i = 0; i <= t.length() - length; i++) {
            String part = t.substring(i, i + length);

            if (part.compareTo(p) <= 0) {
                count++;
            }
        }

        return count;
    }
}