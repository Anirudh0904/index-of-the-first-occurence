public class StrStr {
    public static int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (m == 0) return 0;
        if (n < m) return -1;
        for (int i = 0; i <= n - m; i++) {
            if (haystack.substring(i, i + m).equals(needle)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println(strStr("sadbutsad", "sad"));     // Output: 0
        System.out.println(strStr("leetcode", "leeto"));    // Output: -1
        System.out.println(strStr("hello", "ll"));          // Output: 2
        System.out.println(strStr("aaaaa", "bba"));         // Output: -1
        System.out.println(strStr("", ""));                 // Output: 0
    }
}
