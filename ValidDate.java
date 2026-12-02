import java.util.Scanner;
class ValidDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day: ");
        int day = sc.nextInt();
        System.out.print("Enter month: ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int days = 0;
        if (year > 0 && month >= 1 && month <= 12) {
            if (month == 4 || month == 6 || month == 9 || month == 11)
                days = 30;
            else if (month == 2) {
                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
                    days = 29;
                else
                    days = 28;
            } else
                days = 31;
        }

        if (day >= 1 && day <= days)
            System.out.println("Valid Date");
        else
            System.out.println("Invalid Date");
    }
}