class Cashier {
    int n;
    int discount;
    int customerCount;
    HashMap<Integer,Integer> map=new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
       this.n=n;
       this.discount=discount;
       this.map=new HashMap<>();
        for(int i=0;i<products.length;i++){
           
                map.put(products[i],prices[i]);

            
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double subtotal=0;
        for(int j=0;j<product.length;j++){
    subtotal+=map.get(product[j])*amount[j];
        }
        if(customerCount%n==0){
           subtotal=subtotal*(100-discount)/100.0;
        }
        return subtotal;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */