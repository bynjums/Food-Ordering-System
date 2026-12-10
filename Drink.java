class Drink extends MenuItem {
  
    private static final double CUP_FEE = 3.00; //price cup
  
    public Drink(String code, String name, double price, int stock) {
        super(code, name, "Drink", price, stock);
      
    }

    @Override
    public double computePrice(int qty) {
        return (getPrice() + CUP_FEE) * qty;
    }
  

public Drink(String code, String name, double price, int stock) {
        super(code, name, "Drink", price, stock);
    }
        
   @Override
    public double computePrice(int qty) {
        return (getPrice() + CUP_FEE) * qty;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-5s %-20s %-6s PHP %7.2f   Stock: %d  (+PHP 3 cup/drink)%n", getCode(), getName(), "Drink", getPrice(), getStock());
    }




  
}
