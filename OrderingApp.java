import java.util.Scanner;
public class OrderingApp {

    //using array to select from user
    static MenuItem[] menu = {
        new Meal("M01", "Chicken Adobo Rice",  85.00, 10),
        new Meal("M02", "Pork Sisig",          95.00, 8),
        new Meal("M03", "Beef Tapa",           99.00, 6),
        new Meal("M04", "Pancit Canton",       60.00, 12),
        new Meal("M05", "Burger Steak",        79.00, 9),
        new Drink("D01", "Iced Tea",           35.00, 15),
        new Drink("D02", "Milk Tea",           65.00, 10),
        new Drink("D03", "Iced Coffee",        70.00, 8),
        new Drink("D04", "Bottled Water",      20.00, 20),
        new Drink("D05", "Mango Shake",        75.00, 7)
    };

  
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
      
        do {
            System.out.println();
            System.out.println("      CANTEEN ORDERING SYSTEM      ");
            System.out.println("View menu   [2] Place order   [0] Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    viewMenu();
                    break;
                case 2:
                    placeOrder();
                    break;
                case 0:
                    System.out.println("Thank you for the order");
                    break;
                default:
                    System.out.println("Invalid menu number. Please choose 1, 2 or 0.");
            }
          
        } while (choice != 0);
    }

  
}
