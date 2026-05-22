import java.util.*;

class Solution {
    public int thirdMax(int[] nums) {
        
        Integer[] arr = Arrays.stream(nums)
                              .boxed()
                              .distinct()
                              .toArray(Integer[]::new);

        Arrays.sort(arr, Collections.reverseOrder());

        if (arr.length >= 3) {
            return arr[2];
        }

        return arr[0];
    }
}