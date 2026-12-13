public class single_number {
    public static int occursOnce(int[] a, int n) {
        int xor = 0;
        for (int i = 0; i < n; i++) {
            xor = xor ^ a[i];
        }
        return xor;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 3, 5, 3, 2, 5, 8 };
        int n = nums.length;
        int singleNumber = occursOnce(nums, n);
        System.out.println("Single number in the array is " + singleNumber);
    }
}
