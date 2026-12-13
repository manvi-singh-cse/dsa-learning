import java.util.HashMap;

public class single_number_II {
    public static int elementThatAppearsOnce(int[] nums) {
        HashMap<Integer, Integer> frequency = new HashMap<>();
        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }
        for (int num : frequency.keySet()) {
            if (frequency.get(num) == 1) {
                return num;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 3, 5, 3, 2, 2, 3, 8, 8, 8 };
        int singleNumber = elementThatAppearsOnce(nums);
        System.out.println("Single number in the array is " + singleNumber);
    }
}
