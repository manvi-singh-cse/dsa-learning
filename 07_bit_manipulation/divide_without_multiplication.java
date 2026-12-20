public class divide_without_multiplication {
    public static int divideTwoInteger(int dividend, int divisor) {
        boolean negative = (dividend < 0) ^ (divisor < 0);
        long dividendAbs = Math.abs((long) dividend);
        long divisorAbs = Math.abs((long) divisor);

        long quotient = 0;

        for (int shift = 31; shift >= 0; shift--) {
            long chunk = divisorAbs << shift;

            if (chunk <= dividendAbs) {
                dividendAbs -= chunk;
                quotient += 1L << shift;
            }
        }

        long result = negative ? -quotient : quotient;

        if (result > Integer.MAX_VALUE)
            return Integer.MAX_VALUE;
        if (result < Integer.MIN_VALUE)
            return Integer.MIN_VALUE;

        return (int) result;
    }

    public static void main(String[] args) {
        int dividend = 10;
        int divisor = 3;
        System.out.println(divideTwoInteger(dividend, divisor));
    }
}
