import java.util.Scanner;

public class BinayTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++){
                if((i+j) % 2==0)
                    System.out.print(1 + " ");
                else
                    System.out.print(0 + " ");
                
            }
            System.out.println();
        }
    }
}

/*
 * Here in if condition if i==j(diagonal) and (i+j) %2 == 0 (even no) 1
 * And else is 0
 * Or remove the diagonal part if i+j is odd then 0 and i+j is even then 1
 */
