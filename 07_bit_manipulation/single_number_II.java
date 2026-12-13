import java.util.HashMap;

public class single_number_II {
    public static int elementThatAppearsOnce(int[] nums) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int sum = 0;
            for (int num : nums) {
                if (((num >> i) & 1) == 1) {
                    sum++;
                }
            }
            if (sum % 3 != 0) {
                result = result | (1 << i);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 3, 5, 3, 2, 2, 3, 8, 5, 5 };
        int singleNumber = elementThatAppearsOnce(nums);
        System.out.println("Single number in the array is " + singleNumber);
    }
}
