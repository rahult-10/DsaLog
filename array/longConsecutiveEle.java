import java.util.HashSet;
import java.util.Set;

public class longConsecutiveEle {
    public int longConsecutiveEle(int[] nums){
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int res = 0;
        for(int num : set){
            if(!set.contains(num-1)){
                int current = num;
                int count = 1;
                while(set.contains(current+1)){
                    current++;
                    count++;
                }
                res = Math.max(res, count);
            }
        }
        return res;
    }
    
// OR->
    public int longConsecutive(int[] nums){
        if(nums.length == 0) return 0;
        Arrays.sort(nums);
        int res = 1;
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                continue;
            }

            if (nums[i] == nums[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }
            res = Math.max(res, count);
        }
        return res;
    }
    
}