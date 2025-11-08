import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public int[] findTwoSum(int[] nums, int target){

        HashMap<Integer,Integer> map=new HashMap<>();
        for (int i = 0; i <nums.length ; i++) {
            int number= target-nums[i];
            if(map.containsKey(number)){
                return new int[]{i, map.get(number)};
            }
            map.put(nums[i],i);
        }

        return new int[]{};
    }
    public static void main(String[] args) {

        TwoSum twoSum =new TwoSum();
        int[] a = {1,2,3,4};
        int[] res=twoSum.findTwoSum(new int[]{2,11,7,15},9);
        System.out.println(Arrays.toString(res));
    }
}

//[2,7,11,15]
