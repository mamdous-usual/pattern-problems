import java.util.Scanner;

public class Rhombus { // Spaces + square
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<n+1-i; j++){ // spaces
                System.out.print("  ");
            }
            for(int j=1; j<=n; j++){ // square stars
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
