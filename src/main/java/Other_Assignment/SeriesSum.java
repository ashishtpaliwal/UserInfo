package Other_Assignment;

import java.util.Scanner;

public class SeriesSum {



	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   

        int[] arr = new int[n];
       

        
        arr[0] = 1;   
        arr[1] = 8;
        arr[2] = 1;
        arr[3] = 9;

        for (int i = 3; i < n; i++) {

            if (i % 2 == 0) {
              
                arr[i] = arr[i - 2] + arr[i - 4 ];
            } else {
               
                arr[i] = arr[i - 3] + arr[i - 2];
            }
        }
       int sum = 0;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + ", ");
           sum = sum+  arr[i];
           
        }

        System.out.print("\nSum = " + sum);
    }
}