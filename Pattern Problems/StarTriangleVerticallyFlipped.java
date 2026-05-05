import java.util.Scanner;

public class StarTriangleVerticallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){ // lines
            for(int j=1; j< n+1-i; j++) { // spaces
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){ // stars
                System.out.print("* ");
            }
            System.out.println();
        }
    
    }
}
