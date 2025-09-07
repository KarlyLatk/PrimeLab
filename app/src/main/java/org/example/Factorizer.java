package org.example;

import java.util.ArrayList;

public class Factorizer {
  public ArrayList<Integer> primeFactors(Integer n) {
    // Implement your code here!
    ArrayList<Integer> array = new ArrayList<>();
    if(n > 1){
       while (n%2 == 0){
         array.add(2);
         n = n/2;
       }
       for(int i = 3; i <= Math.sqrt(n); i+=2){
         while (n%i == 0) {
           array.add(i);
           n = n / i;
         }
       }
       if(n > 2){
         array.add(n);
       }
    }

    return array;

  }
}
