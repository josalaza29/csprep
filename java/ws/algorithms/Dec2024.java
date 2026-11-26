package algorithms;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author JOSALAZA
 */
public class Dec2024 {

    public static int lengthOfLongestSubstring(String s) {
        int res = 0;
        Map<Character, Integer> tracker = new HashMap<Character, Integer>();
        int l = 0, r = 0;
        while (r < s.length()) {
            Character c = s.charAt(r);
            if (tracker.containsKey(c)) {
                l = Math.max(l, tracker.get(c));
            }
            res = Math.max(res, (r - l + 1));
            tracker.put(c, r+1);
            r++;
        }
        return res;
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int totalLength = nums1.length + nums2.length;
        int[] ordered = new int[totalLength];

        int p1 = 0, p2 = 0, po = 0;
        while (p1 < nums1.length && p2 < nums2.length) {
            if (nums1[p1] < nums2[p2]) {
                ordered[po] = nums1[p1];
                p1++;
            } else {
                ordered[po] = nums2[p2];
                p2++;
            }
            po++;
        }

        while (p1 < nums1.length) {
            ordered[po] = nums1[p1];
            p1++;
            po++;
        }
        while (p2 < nums2.length) {
            ordered[po] = nums2[p2];
            p2++;
            po++;
        }

        boolean isEven = totalLength % 2 == 1;
        System.out.println(Arrays.toString(ordered));
        return isEven ? ordered[totalLength/2]/1.0 : (ordered[totalLength/2] + ordered[(totalLength/2)-1]) /2.0;
    }

    public static ListNode sortList(ListNode head) {
        ListNode res = head;

        return res;
    }

    public static void main(String[] args) {
        // System.out.println(lengthOfLongestSubstring("abcabcbb"));
        // System.out.println(lengthOfLongestSubstring("bbbbbb"));
        // System.out.println(lengthOfLongestSubstring("pwwkew"));
        // System.out.println(findMedianSortedArrays(new int[]{1,3}, new int[]{2}));
        // System.out.println(findMedianSortedArrays(new int[]{1,2}, new int[]{3,4}));
        // System.out.println(findMedianSortedArrays(new int[]{1, 2, 3, 4, 5}, new int[]{6,7,8,9,10,11,12,13,14,15,16,17}));
        ListNode trial = new ListNode().genList(new int[] {10, 1, 60, 30, 5});
        System.err.println(new ListNode().printList(sortList(trial)));
    }
}
