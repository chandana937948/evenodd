import java.util.Scanner;

public class arrayaddition1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the rows and col");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] d = new int[r][c];
        System.out.println("enter the first matrix");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter the second matrix");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        System.out.println("addition of two matrix");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                d[i][j] = a[i][j] +b[i][j];
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                System.out.print(d[i][j]+" ");
            }
            System.out.println();
        }

    }

}
