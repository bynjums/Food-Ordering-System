//parent of the foods drinks
 abstract class MenuItem {
  
    private String code;
    private String name;
    private String category;
    private double price;
    private int stock;

    public MenuItem(String code, String name, String category, double price, int stock) 
   {
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
   
//getters
    public String getCode()     { return code; }
    public String getName()     { return name; }
    public String getCategory() { return category; }
    public double getPrice()    { return price; }
    public int getStock()       { return stock; }


   
// control stock
      public boolean hasStock(int qty) {
          return qty >= 1 && qty <= stock;
    }
   
        public void reduceStock(int qty) {
        
           if (hasStock(qty)) {
               stock -= qty;
         }
      }

      //pricing
       public abstract double computePrice(int qty);

        //spacing for output
         public void displayInfo() {
             System.out.printf("%-5s %-20s %-6s PHP %7.2f   Stock: %d%n", code, name, category, price, stock);
 
         
         }





   


   
 }








