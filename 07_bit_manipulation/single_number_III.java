import java.util.Arrays;

public class single_number_III {
    public static int[] singleNumber(int[] arr) {
        int xorResult = 0;
        for (int num : arr) {
            xorResult ^= num;
        }

        int mask = xorResult & -xorResult;
        int group1 = 0;
        int group2 = 0;

        for (int num : arr) {
            if ((num & mask) != 0) {
                group1 ^= num;
            } else {
                group2 ^= num;
            }
        }
        return new int[] { group1, group2 };
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 1, 3, 2, 5 };
        int[] answer = singleNumber(arr);
        System.out.println(Arrays.toString(answer));
    }
}
