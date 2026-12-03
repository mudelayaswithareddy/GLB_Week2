class PowXN  {
    public double myPow(double x, int n) {
        long N = n; // Use long to prevent integer overflow when n = Integer.MIN_VALUE
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        
        double result = 1.0;
        double currentProduct = x;
        
        while (N > 0) {
            // If the current bit of N is 1, multiply the result by currentProduct
            if (N % 2 == 1) {
                result *= currentProduct;
            }
            // Square the base for the next bit
            currentProduct *= currentProduct;
            N /= 2; // Shift to the next bit
        }
        
        return result;
    }
}