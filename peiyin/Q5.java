package fop_lab3;

import java.util.Scanner;

public class Q5 {
 public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        //Cramer's rule
        System.out.print("Cramer's Rule: ");
        System.out.print("\nax+by=e, cx+dy=f");
        System.out.print("\nx=(ed-bf)/(ad-bc)");
        System.out.print("\ny=(af-ec)/(ad-bc)");
        
        //Enter values
        System.out.print("\nEnter the valur of a: ");
        int a = input.nextInt();
        System.out.print("Enter the valur of b: ");
        int b = input.nextInt();
        System.out.print("Enter the valur of c: ");
        int c = input.nextInt();
        System.out.print("Enter the valur of d: ");
        int d = input.nextInt();
        System.out.print("Enter the valur of e: ");
        int e = input.nextInt();
        System.out.print("Enter the valur of f: ");
        int f = input.nextInt();
        
        //Formula
        int x = ((e*d)-(b*f))/((a*d)-(b*c));
        int y = ((a*f)-(e*e))/((a*d)-(b*c));

        //Output
        System.out.print("x = " + x);
        System.out.print("\ny = " + y);

        //Condition
        if((a*d)-(b*c)==0){
            System.out.print("The equation has no solution");
        }
    }
}   
