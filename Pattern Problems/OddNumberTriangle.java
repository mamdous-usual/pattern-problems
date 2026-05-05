import java.util.Scanner;
public class OddNumberTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            int oddNumber = 1; // resets every time 
            for(int j=1; j<=i; j++){
                System.out.print(oddNumber+" ");
                oddNumber += 2; // For odd number 
            }
            System.out.println();
        }
    }
}
