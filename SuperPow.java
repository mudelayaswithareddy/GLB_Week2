class SuperPow {
    public int superPow(int a, int[] b) {
        int mod = 1337;
        a = a % mod;
        int result = 1;

        for (int digit : b) {
            result = pow(result, 10, mod) * pow(a, digit, mod) % mod;
        }

        return result;
    }

    public int pow(int a, int b, int mod) {
        int result = 1;

        while (b > 0) {
            result = (result * a) % mod;
            b--;
        }

        return result;
    }
}