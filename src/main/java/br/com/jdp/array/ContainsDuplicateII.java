package br.com.jdp.array;

import java.util.HashMap;

/**
 * time complexity: O(n)
 * space complexity: O(n)
 */
public class ContainsDuplicateII {
    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k == 0) return false;

        var map = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]) && Math.abs(i - map.get(nums[i])) <= k) {
                return true;
            } else {
                map.put(nums[i], i);
            }
        }

        return false;
    }

//    public boolean containsNearbyDuplicate(int[] nums, int k) {
//        Set<Integer> window = new HashSet<>();
//
//        for (int i = 0; i < nums.length; i++) {
//            if (i > k) {
//                window.remove(nums[i - k - 1]);
//            }
//            if (!window.add(nums[i])) {
//                return true;
//            }
//        }
//
//        return false;
//    }
}

