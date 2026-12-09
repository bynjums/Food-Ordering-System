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
            System.out.println("Select: (1) Menu   (2) Place order   (0) Exit");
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
    static void viewMenu() {
        System.out.println();
        System.out.println("CODE  NAME                 TYPE   PRICE            STOCK");
        for (MenuItem item : menu) {
            item.displayInfo();
        }
    }

    //place order (2)
    static void placeOrder() {
        MenuItem[] orderItems = new MenuItem[menu.length];
        int[] orderQty = new int[menu.length];
        int lineCount = 0;

        viewMenu();
        System.out.println();
        System.out.println("Add items one at a time. Enter 0 when done.");

        while (true) {
            System.out.print("Enter the item code (Enter 0 to finish): ");
            String code = sc.nextLine().trim();

            if (code.equals("0")) {
                break;
            }
            MenuItem item = findItem(code);
            if (item == null) {
                System.out.println("Unknown item code: " + code);
                continue;
            }
            int qty = readInt("Quantity for " + item.getName() + ": ");
            if (qty < 1) {
                System.out.println("Quantity must be at least 1.");
                continue;
            }
            
    // check against stock already reserved in this order
            int index = findLine(orderItems, lineCount, item);
            int alreadyOrdered = (index >= 0) ? orderQty[index] : 0;

            if (!item.hasStock(alreadyOrdered + qty)) {
                System.out.println("Not enough stock. Remaining: " + (item.getStock() - alreadyOrdered));
                continue;
            }

            if (index >= 0) {
                orderQty[index] += qty;
            } else {
                orderItems[lineCount] = item;
                orderQty[lineCount] = qty;
                lineCount++;
            }
            System.out.println("Added " + qty + " x " + item.getName());
        }

        if (lineCount == 0) {
            System.out.println("Order is empty. Nothing was changed.");
            return;
        }
        
        // ask for discount legit
        boolean qualifies = askYesNo("Are you a student/senior/PWD? (Y/N): ");
        printReceipt(orderItems, orderQty, lineCount, qualifies);
    }

    // ---------- RECEIPT + STOCK UPDATE ----------
    static void printReceipt(MenuItem[] items, int[] qtys, int count, boolean qualifies) {
        System.out.println();
        System.out.println("                RECEIPT                 ");
        System.out.printf("%-20s %5s %12s%n", "ITEM", "QTY", "LINE TOTAL");

        double subtotal = 0;
        for (int i = 0; i < count; i++) {
            double line = items[i].computePrice(qtys[i]);
            subtotal += line;
            System.out.printf("%-20s %5d %12.2f%n", items[i].getName(), qtys[i], line);
        }

        double discount = 0;
        if (qualifies) {
            Discountable d = new StudentSeniorDiscount();
            discount = d.applyDiscount(subtotal);
        }
        double total = subtotal - discount;

        System.out.println("---------------------------------------");
        System.out.printf("%-26s PHP %9.2f%n", "SUBTOTAL", subtotal);
        System.out.printf("%-26s PHP %9.2f%n", "DISCOUNT", discount);
        System.out.printf("%-26s PHP %9.2f%n", "TOTAL", total);

    //stock drops when order
        for (int i = 0; i < count; i++) {
            items[i].reduceStock(qtys[i]);
        }
        System.out.println("Order complete. Stock updated.");
    }

    static MenuItem findItem(String code) {
        for (MenuItem item : menu) {
            if (item.getCode().equalsIgnoreCase(code)) {
                return item;
            }
        }
        return null;
    }
    static int findLine(MenuItem[] items, int count, MenuItem target) {
        for (int i = 0; i < count; i++) {
            if (items[i] == target) {
                return i;
            }
        }
        return -1;
    }
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    static boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("Y")) return true;
            if (line.equalsIgnoreCase("N")) return false;
            System.out.println("Please type Y or N. (Y = Yes, N = No");
        }
    }

}
