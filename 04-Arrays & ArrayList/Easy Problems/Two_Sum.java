import java.util.Arrays;

public class Two_Sum {
    public static void main(String[] args) {
        int[] nums = {3,3};
        int target = 6;
        int[] answer = new int[2];

        for (int i = 1; i < nums.length; i++) {
            if(nums[i-1] + nums[i] == target) {
                answer[0] = i-1;
                answer[1] = i;
            }
        }
        System.out.println(Arrays.toString(nums) + " Target: " + target);
        System.out.println(Arrays.toString(answer));
    }
}
