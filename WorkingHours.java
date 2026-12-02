import java.util.Scanner;

public class WorkingHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter login hour: ");
        int lh = sc.nextInt();

        System.out.print("Enter login minutes: ");
        int lm = sc.nextInt();

        System.out.print("Enter logout hour: ");
        int oh = sc.nextInt();

        System.out.print("Enter logout minutes: ");
        int om = sc.nextInt();

        int login = lh * 60 + lm;
        int logout = oh * 60 + om;

        int total = logout - login;

        System.out.println("Working Hours: " + (total / 60));
        System.out.println("Working Minutes: " + (total % 60));

        sc.close();
    }
}