class Cashier {
    int n, d, c;
    int[] p = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        d = 100 - discount;
        this.n = n;

        for (int i = 0; i < products.length; i++)
            p[products[i]] = prices[i];
    }

    public double getBill(int[] product, int[] amount) {
        double sum = 0;

        for (int i = 0; i < product.length; i++)
            sum += (double) p[product[i]] * amount[i];

        if (++c == n) {
            c = 0;
            return sum * d / 100.0;
        }

        return sum;
    }
}