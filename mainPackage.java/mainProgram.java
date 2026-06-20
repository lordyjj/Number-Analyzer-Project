package mainPackage;
import java.util.*;
import evenPackage.*;
import oddPackage.*;
import primePackage.*;
import averagePackage.*;

public class mainProgram{
   public static void main(String [] args){
      Scanner sc = new Scanner(System.in);

      System.out.print("How many numbers will you enter? ");
        int num = sc.nextInt();
       
        System.out.println();

        int [] arr = new int[num];

    for(int i = 0; i < arr.length; i++){
        System.out.print("Enter number "+ (i+1) + ":");
        arr [i] = sc.nextInt();
    }
       System.out.println();

    oddAnalyzer o = new oddAnalyzer();
    evenAnalyzer e = new evenAnalyzer();
    primeAnalyzer p = new primeAnalyzer();
    averageAnalyzer a = new averageAnalyzer();
 
    e.even(arr);
    o.odd(arr);
    p.prime(arr);
    a.average(arr);

    }
}