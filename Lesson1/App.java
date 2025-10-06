import java.util.Scanner;
public class App {
    public static void main(String args[]) {
        
        // ask how apples they want
        // ask how many oranges they want
        // apples cost $0.50
        // oranges cost $0.75
        // calculate total cost
        // display total cost
        // more than 10 items, reduce cost by 2 dollars
        // say have a nice day!!

        Scanner scanner = new Scanner(System.in);
        System.out.println("how many apples do you want: ");
        int apples = scanner.nextInt();
        System.out.println("how many oranges do you want: ");
        int oranges = scanner.nextInt();

        double appleTotal = 0.50*apples;
        double orangeTotal = 0.75*oranges;
        double total = appleTotal + orangeTotal;
        double totalItems = apples + oranges;

        if (totalItems >= 10) {
            total -= 2;
        }
        
        System.out.println("your total is: " + total);

        System.out.println("have a nice day!!");
    }
}