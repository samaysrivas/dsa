package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class array {
    public static void main(String[] args){
        //to find the largest element in the array
        int no_of_elements = 0;
        System.out.print("Enter the number git add .of elements you want in an array:");
        System.out.println();
        Scanner sc= new Scanner(System.in);
        no_of_elements = sc.nextInt();
        int[] ar= new int[no_of_elements];
        for(int i=0; i<= no_of_elements-1; i++){
            ar[i]=sc.nextInt();
        }
        Arrays.sort(ar);
        System.out.println(ar[no_of_elements-1]);

    }
}
