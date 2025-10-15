import java.util.*;

public class TwoD {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

    
        System.out.println("Enter the row size for matrix 1:");
        int row1 = s.nextInt();
        System.out.println("Enter the column size for matrix 1:");
        int col1 = s.nextInt();

        int[][] arr1 = new int[row1][col1];

        System.out.println("Enter elements for matrix 1:");
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col1; j++) {
                arr1[i][j] = s.nextInt();
            }
        }

    
        System.out.println("Enter the row size for matrix 2:");
        int row2 = s.nextInt();
        System.out.println("Enter the column size for matrix 2:");
        int col2 = s.nextInt();

        int[][] arr2 = new int[row2][col2];

        System.out.println("Enter elements for matrix 2:");
        for (int i = 0; i < row2; i++) {
            for (int j = 0; j < col2; j++) {
                arr2[i][j] = s.nextInt();
            }
        }

       
        System.out.println("Matrix 1 elements:");
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col1; j++) {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        `
        System.out.println("Matrix 2 elements:");
        for (int i = 0; i < row2; i++) {
            for (int j = 0; j < col2; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }


        if (col1 != row2) {
            System.out.println("Matrix multiplication not possible: incompatible dimensions.");
        } else {
        
            int[][] product = new int[row1][col2];

            for (int i = 0; i < row1; i++) {
                for (int j = 0; j < col2; j++) {
                    product[i][j] = 0;
                    for (int k = 0; k < col1; k++) {
                        product[i][j] += arr1[i][k] * arr2[k][j]; // Corrected to add the product
                    }
                }
            }

          

            System.out.println("Product of matrix 1 and matrix 2 is:");
            for (int i = 0; i < row1; i++) {
                for (int j = 0; j < col2; j++) {
                    System.out.print(product[i][j] + " ");
                }
                System.out.println();
            }
        }

        s.close();
    }
}

