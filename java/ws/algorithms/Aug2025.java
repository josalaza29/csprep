
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

public class Aug2025 {

    public static void main(String[] args) {
        // Example usage of the class
        System.out.println("Welcome to the Aug2025 algorithm class!");
        Aug2025 instance = new Aug2025();
        // String[] emails1 = new String[]{"test.email+alex@leetcode.com", "test.e.mail+bob.cathy@leetcode.com", "testemail+david@lee.tcode.com"};
        // String[] emails2 = new String[]{"a@leetcode.com", "b@leetcode.com", "c@leetcode.com"};
        // System.out.println("Unique emails count for first set: " + instance.numUniqueEmails(emails1));
        // System.out.println("Unique emails count for second set: " + instance.numUniqueEmails(emails2));

        // LCS Example
        // String s1 = "ABCBDAB";
        // String s2 = "BDCAB";
        // String lcs = instance.longestCommonSubsequence(s1, s2);
        // System.out.println("LCS of '" + s1 + "' and '" + s2 + "' is: '" + lcs + "' (length: " + lcs.length() + ")");

        //System.out.println(instance.decompressStr("3[abc]4[ab]c").equals("abcabcabcababababc"));
        //System.out.println(instance.decompressStr("10[a]").equals("aaaaaaaaaa"));
        System.out.println(instance.decompressStr("2[3[a]b]"));//.equals("aaabaaab"));
    }

    public String decompressStr(String s) {
        Stack<Integer> countStack = new Stack<Integer>();
        int currentRep = 0;
        StringBuilder currentSegment = new StringBuilder();
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                currentRep = currentRep * 10 + (c - '0');
                continue;
            } 
            if (currentRep != 0 ){
                 String segment = currentSegment.toString();
                for (int i = 0; i < currentRep; i++) {
                    result.append(segment);
                }
                currentSegment.setLength(0); // Clear the current segment
                currentRep = 0; // Reset currentRep after processing
            }
            if (c == '[') {
                countStack.add(currentRep);
                currentRep = 0;
                continue;
            }
            if (c == ']') {
                currentRep = countStack.pop();
                continue;
            }
            currentSegment.append(c);
        }
        if (currentSegment.length() > 0) {
            // If there's any remaining segment, append it to the result
            String segment = currentSegment.toString();
            result.append(segment);
        }
        return result.toString();
    }

    /**
     * Returns the Longest Common Subsequence (LCS) of two strings using dynamic
     * programming.
     *
     * @param s1 First string
     * @param s2 Second string
     * @return The LCS string
     */
    public String longestCommonSubsequence(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        // Build the dp table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // Reconstruct the LCS string
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        return lcs.reverse().toString();
    }

    public int numUniqueEmails(String[] emails) {
        Set<String> resultList = new HashSet<String>();
        for (String email : emails) {
            String[] parts = email.split("@");
            if (parts.length != 2) {
                continue; // Skip invalid emails
                // Can also throw error
            }
            String localName = parts[0];
            String domainName = parts[1];

            // Check domain name
            if (domainName.isEmpty() || (!domainName.endsWith(".com") && domainName.length() <= 4)) {
                continue; // Skip invalid emails
            }

            // Process local name
            StringBuilder processedLocalName = new StringBuilder();
            for (char c : localName.toCharArray()) {
                if (c == '+') {
                    break;
                }
                if (c == '.') {
                    continue; // Skip dots in local name
                }
                processedLocalName.append(c);
            }

            resultList.add(processedLocalName.toString() + "@" + domainName);
        }
        return resultList.size();
    }

    /**
     * You are given an integer array arr. From some starting index, you can
     * make a series of jumps. The (1st, 3rd, 5th, ...) jumps in the series are
     * called odd-numbered jumps, and the (2nd, 4th, 6th, ...) jumps in the
     * series are called even-numbered jumps. Note that the jumps are numbered,
     * not the indices. You may jump forward from index i to index j (with i <
     * j) in the following way:
     *
     * During odd-numbered jumps (i.e., jumps 1, 3, 5, ...), you jump to the
     * index j such that arr[i] <= arr[j] and arr[j] is the
     * smallest possible value. If there are multiple such indices j, you can only jump to the smallest such index j.
     *
     * During even-numbered jumps (i.e., jumps 2, 4, 6, ...), you jump to the index j such that arr[i]
     * >= arr[j] and arr[j] is the largest possible value. If there are multiple
     * such indices j, you can only jump to the smallest such index j.
     *
     * It may be the case that for some index i, there are no legal jumps.
     *
     * A starting index is good if, starting from that index, you can reach the
     * end of the array (index arr.length - 1) by jumping some number of times
     * (possibly 0 or more than once). Return the number of good starting
     * indices.
     */
    public int oddEvenJumps(int[] arr) {
        return 0; // Placeholder for the oddEvenJumps method
    }

    public String licenseKeyFormatting(String s, int k) {
        int count = 0;
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) != '-') {
                ans.append(Character.toUpperCase(s.charAt(i)));
                count++;
                if (count == k) {
                    ans.append('-');
                    count = 0;
                }
            }
        }
        // Make sure that the last character is not a dash
        if (ans.length() > 0 && ans.charAt(ans.length() - 1) == '-') {
            ans = new StringBuilder(ans.substring(0, ans.length() - 1));
        }
        // Reversing the string
        ans.reverse();
        return ans.toString();
    }

    public int totalFruit(int[] fruits) {
        int p1 = 0, p2 = 0;
        Map<Integer, Integer> basket = new HashMap<Integer, Integer>();
        while (p2 < fruits.length) {
            basket.put(fruits[p2], basket.getOrDefault(fruits[p2], 0) + 1);
            if (basket.size() > 2) {
                basket.put(fruits[p1], basket.get(fruits[p1]) - 1);
                if (basket.get(fruits[p1]) == 0) {
                    basket.remove(fruits[p1]);
                }
                p1++;
            }
            p2++;
        }
        return p2 - p1; // Placeholder for the totalFruit method
    }

    HashMap<Integer, Integer> track = new HashMap<Integer, Integer>();
    HashMap<Integer, Integer> memo = new HashMap<Integer, Integer>();
    private int dp(int current) {
        if (current == 0) {
            return 0;
        }

        if (current == 1) {
            return track.getOrDefault(1, 0);
        }
        
        if (memo.containsKey(current)) {
            return memo.get(current);
        }

        int gain = track.getOrDefault(current, 0);
        memo.put(current, Math.max(dp(current - 1), dp(current - 2) + gain));
        return memo.get(current);
    }

    public int deleteAndEarn(int[] nums) {
        int max = 0;    
                
        for (int i = 0; i < nums.length; i++) {
            track.put(nums[i], track.getOrDefault(nums[i], 0) + nums[i]);
            max = Math.max(max, nums[i]);
        }
        return dp(max);
    }
}
