/*
* Module 1 Assignement 3
* Author:  Tucker Vanderwielen
* Date: 4/13/2026
* Description: This program checks if two 3 by 3 matrices are identical. It takes user input for both matrices and then compares them element by element. 
* If any element is different, it returns false and prints that the arrays are not identical. If all elements are the same, it returns true and prints that the arrays are identical.
*/




import java.util.Scanner; //used to take user input

public class IdenticalArrays 
{
    public static void main(String[] args) 
    {
    //initializing two 2D arrays
        int[][] m1 = new int[3][3];
        int[][] m2 = new int[3][3];
        Scanner input = new Scanner(System.in);
        System.out.println("Enter m1 (a 3 by 3 matrix) row by row:");
        for (int i = 0; i < m1.length; i++) 
            {
            for (int j = 0; j < m1[i].length; j++) 
                {
                m1[i][j] = input.nextInt();
            }
        }

        System.out.println("Enter m2 (a 3 by 3 matrix) row by row:");
        for (int i = 0; i < m2.length; i++) 
        {
            for (int j = 0; j < m2[i].length; j++) 1
            {
            m2[i][j] = input.nextInt();
            }
        }
         
        input.close(); //closing the scanner to prevent resource leaks

        //runs the equals method to check if the two arrays are identical and prints the result
        if (equals(m1, m2)) 
        {
            System.out.println("The two arrays are identical");
        } else 
        {
            System.out.println("The two arrays are not identical");
        }

    }


    public static boolean equals(int[][] m1, int[][] m2)
    {
        for (int i = 0; i < m1.length; i++) 
        {
            for (int j = 0; j < m1[i].length; j++) 
            {
                if (m1[i][j] != m2[i][j]) 
                {
                    return false; // returns false if any element is not identical escaping the loop early
                }
            }
        }
        return true; // returns true if all elements are identical
    }
}