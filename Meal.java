class Meal extends MenuItem {
    private static final double PACKING_FEE = 5.00; //fee per order
    
       public Meal(String code, String name, double price, int stock) {
         super(code, name, "Meal", price, stock);


@Override
    public double computePrice(int qty) {
        return (getPrice() * qty) + PACKING_FEE;    
    }
    
@Override
    public void displayInfo() {
        System.out.printf("%-5s %-20s %-6s PHP %7.2f   Stock: %d  (+PHP 5 packing/line)%n", getCode(), getName(), "Meal", getPrice(), getStock());
    } 
    
}
