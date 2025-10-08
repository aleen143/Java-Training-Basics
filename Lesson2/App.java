public class App {
    public static void  main(String args[]) {
        int[] testScores = {76, 53, 89, 100, 32, 98};
        int[] moreTestScores = new int[5];

        testScores[3] = 90;
        System.out.println(testScores);
        System.out.println(testScores[3]);
    }
}