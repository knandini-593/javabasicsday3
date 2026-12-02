import java.util.Scanner;
class RemainingBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter available money: ");
        double money = sc.nextDouble();
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter product " + i + " price: ");
            total = total + sc.nextDouble();
        }

        double balance = money - total;

        System.out.println("Total Purchase Amount: Rs." + total);
        System.out.println("Remaining Balance: Rs." + balance);
    }
}