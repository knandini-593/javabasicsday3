import java.util.Scanner;
public class FuelCost {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        System.out.print("Enter distance:");
        double distance=sc.nextDouble();
        System.out.print("Enter Mileage:");
        double Mileage=sc.nextDouble();
        System.out.print("Enter fuel price:");
        double price=sc.nextDouble();
        double fuel=distance / Mileage;
        double cost=fuel*price;
        System.out.println("fuel cost is:Rs." +fuel);
        System.out.println("The total cost is:"+cost);
    }
}
