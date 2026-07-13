public class EvenNumberAnalyzer {

    public static void main(String[] args) {
    int limit = 20;
    int count = 0;
    int sum = 0;
    for (int i = 1; i <= limit; i++) {
        if (i % 2 == 0) {
            System.out.println(i);
            count++;
            sum = sum + i;
            System.out.println("Count: " + count);
            System.out.println("Sum: " + sum);
             }
        }
    }

}




