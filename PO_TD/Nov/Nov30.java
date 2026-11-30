public class Nov30 {
    public static void main(String[] args) {
        Cashier cashier = new Cashier(3, 50, new int[]{1, 2, 3, 4, 5, 6, 7},
        new int[]{100, 200, 300, 400, 300, 200, 100});
        System.out.println(cashier.getBill(new int[]{1, 2}, new int[]{1, 2}));
    }

    static class Cashier {
        private int n;
        private int discount;
        private int count;
        private int[] priceMap;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            this.count = 0;
            this.priceMap = new int[201];
            for (int i = 0; i < products.length; i++) {
                priceMap[products[i]] = prices[i];
            }
        }

        public double getBill(int[] product, int[] amount) {
            count++;
            double total = 0.0;
            for (int i = 0; i < product.length; i++) {
                total += priceMap[product[i]] * amount[i];
            }
            if (count % n == 0) {
                total = total * (100 - discount) / 100.0;
            }
            return total;
        }
    }
}
