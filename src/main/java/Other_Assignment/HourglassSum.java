package Other_Assignment;

import java.util.Scanner;

public class HourglassSum {

	 public static void main(String[] args) {

		 Scanner sc = new Scanner(System.in);
	        int[][] ar1 = new int[4][4];

	   
	        for (int i = 0; i < 4; i++) {
	            for (int j = 0; j < 4; j++) {
	                ar1[i][j] = sc.nextInt();
	            }
	        }


	        for (int i = 0; i <= 1; i++) {
	            for (int j = 0; j <= 1; j++) {

	                int sum = ar1[i][j] + ar1[i][j+1] + ar1[i][j+2] + ar1[i+1][j+1]+ ar1[i+2][j] + ar1[i+2][j+1] + ar1[i+2][j+2];

	         System.out.print(sum + "   ");
	          }
	          System.out.println();
	       }
	    }
	}