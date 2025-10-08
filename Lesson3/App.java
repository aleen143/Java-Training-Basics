import java.util.Scanner;
import java.util.ArrayList;
public class App {
    public static void  main(String args[]) {
        ArrayList<Integer> slices = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        System.out.println("how many slices does friend #1 want: ");
        int friend1 = scanner.nextInt();
        System.out.println("how many slices does friend #2 want: ");
        int friend2 = scanner.nextInt();
        System.out.println("how many slices does friend #3 want: ");
        int friend3 = scanner.nextInt();

        slices.add(friend1);
        slices.add(friend2);
        slices.add(friend3);
        
        double totalSlices = friend1 + friend2 + friend3;

        if (totalSlices >= 15) {
            System.out.println("WOW");
        } else if ((totalSlices <= 15) && (totalSlices >= 10)) {
            System.out.println("NOT BAD");
        } else {
            System.out.println("EAT MORE PIZZA!");
        }
        
    }
}