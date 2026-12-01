class Cashier {

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discount=discount;
        this.n=n;
        for(int i=0;i<products.length;i++){
            price.put(products[i],prices[i]);
        }
    }
   HashMap<Integer,Integer> price=new HashMap<>(); 
   int n,discount; int count=0;
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill=0;
        for(int i=0;i<product.length;i++){
           bill+=price.get(product[i])*amount[i];
        }
        if(count%n==0){
            bill*=(100-discount)/100.0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */