# Java Pattern Printing Programs

A technical reference for pattern printing algorithms and techniques.

---

## Problem Solving Technique

**Step-by-step approach for any pattern:**

1. **Analyze the pattern:**
   - Count total rows
   - Identify elements in each row (spaces, stars, numbers, letters)
   - Note if values increase, decrease, or stay constant

2. **Identify the structure:**
   - Is it a rectangle, square, triangle, pyramid, diamond?
   - Is it hollow or filled?
   - Does it need alignment (left, right, center)?

3. **Determine formulas:**
   - Row number → number of elements relationship
   - Row number → number of spaces relationship
   - Any special conditions (borders, diagonals, etc.)

4. **Choose approach:**
   - Formula-based: Calculate directly from loop variables
   - Counter-based: Use variables that update each iteration

5. **Implement and test:**
   - Start with small input (n=3 or n=4)
   - Verify row by row
   - Adjust formulas if needed

---

## All Pattern Programs

### 1. StarSquare.java
```java
import java.util.Scanner;

public class StarSquare {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();

       for(int i=1; i<=n; i++) {
            for(int j=1; j<=n; j++){
               System.out.print("* ");
           }
           System.out.println();
       }

    }
}
```
**Output (n=4):**
```
* * * * 
* * * * 
* * * * 
* * * * 
```
**Technique:** Basic nested loops.

---

### 2. StarRectangle.java
```java
import java.util.Scanner;

public class StarRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();

        for(int i=1; i<=row; i++) {
            for(int j=1; j<=col; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```
**Output (row=3, col=5):**
```
* * * * * 
* * * * * 
* * * * * 
```
**Technique:** Rectangle with independent dimensions.

---

### 3. StarTriangle.java
```java
import java.util.Scanner;

public class StarTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
* 
* * 
* * * 
* * * * 
* * * * * 
```
**Technique:** Right-angled triangle, `j<=i`.

---

### 4. StarTriangleVerticallyFlipped.java
```java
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
```
**Output (n=5):**
```
        * 
      * * 
    * * * 
  * * * * 
* * * * * 
```
**Technique:** Right-aligned triangle with spaces.

---

### 5. HorizontallyFlippedTriangle.java
```java
import java.util.Scanner;

public class HorizontallyFlippedTriangle {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n+1-i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }  
}
```
**Output (n=5):**
```
* * * * * 
* * * * 
* * * 
* * 
* 
```
**Technique:** Inverted triangle.

---

### 6. DoubleFlippedTriangle.java
```java
import java.util.Scanner;

public class DoubleFlippedTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=n+1-i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
```
**Output (n=5):**
```
* * * * * 
  * * * * 
    * * * 
      * * 
        * 
```
**Technique:** Inverted right-aligned triangle.

---

### 7. HollowRectangle.java
```java
import java.util.Scanner;

public class HollowRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();

        for(int i=1; i<=row; i++){
            for(int j=1; j<=col; j++){
                if (i==1 || i==row || j==1 || j==col) 
                    System.out.print("* ");
                else 
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}
```
**Output (row=5, col=7):**
```
* * * * * * * 
*           * 
*           * 
*           * 
* * * * * * * 
```
**Technique:** Conditional border printing.

---

### 8. Pyramid.java
```java
import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<n+1-i; j++){// spaces
                System.out.print("  ");
            }
            for(int j=1; j<=2*i-1; j++){// stars
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
        * 
      * * * 
    * * * * * 
  * * * * * * * 
* * * * * * * * * 
```
**Technique:** Centered pyramid with formula `2*i-1`.

---

### 9. PyramidNSpNStMethod.java
```java
// it used the technique -> how many spaces and stars are in a line
import java.util.Scanner;

public class PyramidNSpNStMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nsp = n-1, nst = 1;

        for(int i=1; i<=n; i++){
            for(int j=1; j<=nsp; j++){// spaces
                System.out.print("  ");
            }
            for(int j=1; j<=nst; j++){// stars
                System.out.print("* ");
            }
            nsp--;
            nst += 2;
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
        * 
      * * * 
    * * * * * 
  * * * * * * * 
* * * * * * * * * 
```
**Technique:** Counter approach with nsp/nst variables.

---

### 10. Diamond.java
```java
import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nsp = n-1, nst = 1;

        for(int i=1; i<=n; i++){
            for(int j=1; j<=nsp; j++){// spaces
                System.out.print("  ");
            }
            for(int j=1; j<=nst; j++){// stars
                System.out.print("* ");
            }
            nsp--;
            nst += 2;
            System.out.println();
        }

        nsp = 1;
        nst = 2*n-3;
        for(int i=1; i<=n-1; i++){
            for(int j=1; j<=nsp; j++){// spaces
                System.out.print("  ");
            }
            for(int j=1; j<=nst; j++){// stars
                System.out.print("* ");
            }
            nsp++;
            nst-= 2;
            System.out.println();
        }

    }
}
```
**Output (n=5):**
```
        * 
      * * * 
    * * * * * 
  * * * * * * * 
* * * * * * * * * 
  * * * * * * * 
    * * * * * 
      * * * 
        * 
```
**Technique:** Upper + lower pyramid.

---

### 11. Rhombus.java
```java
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
```
**Output (n=5):**
```
        * * * * * 
      * * * * * 
    * * * * * 
  * * * * * 
* * * * * 
```
**Technique:** Tilted square.

---

### 12. Bridge.java
```java
import java.util.Scanner;

public class Bridge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=2*n-1; i++){ // upper line
            System.out.print("* ");
        }
        System.out.println();
        int nsp = 1;

        for(int i=1; i<=n-1; i++) {// Lines
            for(int j=1; j<=n-i; j++){ // j<=n-i not j<=n+1-i because i<=n-1
                System.out.print("* "); // stars
            }
            for(int j=1; j<=nsp; j++){// spaces
                System.out.print("  ");
            }
            for(int j=1; j<=n-i; j++) {//stars
                System.out.print("* ");
            }
            nsp +=2;
            System.out.println();   
        }
    }
}
```
**Output (n=5):**
```
* * * * * * * * * 
* * * *   * * * * 
* * *       * * * 
* *           * * 
*               * 
```
**Technique:** Three sections per row.

---

### 13. StarPlus.java
```java
import java.util.Scanner;

public class StarPlus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // n must be odd
        int n = sc.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n; j++){
                if (i==(n/2)+1 || j==(n/2)+1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
    *     
    *     
* * * * * 
    *     
    *     
```
**Technique:** Middle row/column condition.

---

### 14. StarCross.java
```java
import java.util.Scanner;

public class StarCross {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // n must be odd
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i==j || i+j==n+1) { // i==j for diagonal and i+j==n+1 for other half diagonal (only when i=1)
                    System.out.print("* ");
                } else{
                    System.out.print("  ");
                } 
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
*       * 
  *   *   
    *     
  *   *   
*       * 
```
**Technique:** Diagonal conditions.

---

### 15. NumberSquare.java
```java
import java.util.Scanner;

public class NumberSquare {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
1 2 3 4 5 
1 2 3 4 5 
1 2 3 4 5 
1 2 3 4 5 
1 2 3 4 5 
```
**Technique:** Print column index.

---

### 16. NumberSquare2.java
```java
import java.util.Scanner;

public class NumberSquare2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n; j++){
                System.out.print(i + " "); 
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
1 1 1 1 1 
2 2 2 2 2 
3 3 3 3 3 
4 4 4 4 4 
5 5 5 5 5 
```
**Technique:** Print row index.

---

### 17. NumberTriangle.java
```java
import java.util.Scanner;

public class NumberTriangle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
1 
1 2 
1 2 3 
1 2 3 4 
1 2 3 4 5 
```
**Technique:** Triangle + sequential numbering.

---

### 18. NumberTriangleHorizontallyFlipped.java
```java
import java.util.Scanner;

public class NumberTriangleHorizontallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n+1-i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
1 2 3 4 5 
1 2 3 4 
1 2 3 
1 2 
1 
```
**Technique:** Inverted triangle + numbers.

---

### 19. NumberTriangleVerticallyFlipped.java
```java
import java.util.Scanner;

public class NumberTriangleVerticallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=0; i<=n; i++) {
            for(int j=1; j<n+1-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```

          
        1 
      1 2 
    1 2 3 
  1 2 3 4 
1 2 3 4 5 
```
**Technique:** Right-aligned number triangle.

---

### 20. FloydsTriangle.java
```java
import java.util.Scanner;
public class FloydsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int k = 1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(k +" ");
                k++;
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
1 
2 3 
4 5 6 
7 8 9 10 
11 12 13 14 15 
```
**Technique:** Continuous counter.

---

### 21. OddNumberTriangle.java
```java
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
```
**Output (n=5):**
```
1 
1 3 
1 3 5 
1 3 5 7 
1 3 5 7 9 
```
**Technique:** Reset counter, increment by 2.

---

### 22. BinayTriangle.java
```java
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
```
**Output (n=5):**
```
1 
0 1 
1 0 1 
0 1 0 1 
1 0 1 0 1 
```
**Technique:** Checkerboard with modulo.

---

### 23. NumberSpiral.java
```java
import java.util.Scanner;

public class NumberSpiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=2*n-1; i++){
            for(int j=1; j<=2*n-1; j++){
                int a = i, b = j;
                if(i > n) a = 2*n-i;
                if(j > n) b = 2*n-j;
                System.out.print(Math.min(a,b) + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=4):**
```
1 1 1 1 1 1 1 
1 2 2 2 2 2 1 
1 2 3 3 3 2 1 
1 2 3 4 3 2 1 
1 2 3 3 3 2 1 
1 2 2 2 2 2 1 
1 1 1 1 1 1 1 
```
**Technique:** Mirror positions after center.

---

### 24. AlphabetSquare.java
```java
import  java.util.Scanner;

public class AlphabetSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++) {
                System.out.print((char)(j+64) + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
A B C D E 
A B C D E 
A B C D E 
A B C D E 
A B C D E 
```
**Technique:** Convert to uppercase, `(char)(j+64)`.

---

### 25. AlphabetSquare2.java
```java
import java.util.Scanner;

public class AlphabetSquare2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++) {
                System.out.print((char)(j+96) + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
a b c d e 
a b c d e 
a b c d e 
a b c d e 
a b c d e 
```
**Technique:** Convert to lowercase, `(char)(j+96)`.

---

### 26. AlphabetSquare3.java
```java
import java.util.Scanner;

public class AlphabetSquare3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                System.out.print((char)(i+64) + " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
A A A A A 
B B B B B 
C C C C C 
D D D D D 
E E E E E 
```
**Technique:** Row-based letters.

---

### 27. AlphabetSquare4.java
```java
import java.util.Scanner;

public class AlphabetSquare4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n; j++) {
                if(i%2 != 0) {
                    System.out.print((char)(i+96));
                } else {
                    System.out.print((char)(i+64));
                }
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
aaaaa
BBBBB
ccccc
DDDDD
eeeee
```
**Technique:** Alternating case by row.

---

### 28. AlphabetTriangle.java
```java
import java.util.Scanner;

public class AlphabetTriangle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++){
                System.out.print((char) (j+64)+ " ");
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
A 
A B 
A B C 
A B C D 
A B C D E 
```
**Technique:** Triangle + alphabet.

---

### 29. AlphabetTriangleHorizontallyFlipped.java
```java
import java.util.Scanner;

public class AlphabetTriangleHorizontallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n+1-i; j++){
                System.out.print((char)(j+96) + " ");
            }
            System.out.println();
        }

    
    }
}
```
**Output (n=5):**
```
a b c d e 
a b c d 
a b c 
a b 
a 
```
**Technique:** Inverted alphabet triangle.

---

### 30. AlphabetTriangleVerticallyFlipped.java
```java
import java.util.Scanner;

public class AlphabetTriangleVerticallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<n+1-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print((char)(i+64) +" "); // 65 for A and 97 for b
            }
            System.out.println();
        }
    }
}
```
**Output (n=5):**
```
        A 
      B B 
    C C C 
  D D D D 
E E E E E 
```
**Technique:** Right-aligned alphabet triangle.

---

### 31. AlphaNumericTriangle.java
```java
import java.util.Scanner;

public class AlphaNumericTriangle {

   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();

       for(int i=1; i<=n; i++) {
           for(int j=1; j<=i; j++) {
               if(i%2 != 0) {
                   System.out.print(j +" ");
               } else {
                   System.out.print((char)(j+64) + " ");
               }
           }
           System.out.println();
       }
   }
}
```
**Output (n=5):**
```
1 
A B 
1 2 3 
A B C D 
1 2 3 4 5 
```
**Technique:** Alternating numbers/letters by row.

---

## Key Formulas and Techniques

| Formula | Expression | Use Case |
|---------|-----------|----------|
| Odd number sequence | `2*i-1` | Pyramid stars per row |
| Decreasing spaces | `n+1-i` or `n-i` | Right alignment |
| Increasing spaces | `i-1` or `i` | Inverted patterns |
| Mirror after center | `2*n-i` | Symmetric patterns |
| Checkerboard | `(i+j)%2` | Binary patterns |
| Main diagonal | `i==j` | Diagonal patterns |
| Anti-diagonal | `i+j==n+1` | Cross patterns |
| Border condition | `i==1 \|\| i==n \|\| j==1 \|\| j==n` | Hollow shapes |
| Uppercase letters | `(char)(num+64)` | A=65 |
| Lowercase letters | `(char)(num+96)` | a=97 |
