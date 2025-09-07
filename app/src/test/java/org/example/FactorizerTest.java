package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;

class FactorizerTest {
  @Test
  void itReturnsAnEmptyListForZero() {
    Factorizer factorizer = new Factorizer();
    assertEquals(factorizer.primeFactors(0), new ArrayList<Integer>());
  }
  @Test
  void itReturnsAnEmptyListForOne() {
    Factorizer factorizer = new Factorizer();
    assertEquals(factorizer.primeFactors(1), new ArrayList<Integer>());
  }
  @Test
  void itReturnsTwoForTwo(){
    Factorizer factorizer = new Factorizer();
    assertEquals(factorizer.primeFactors(2), Arrays.asList(2));
  }
  @Test
  void itReturnsTheRightListForNine(){
    Factorizer factorizer = new Factorizer();
    assertEquals(factorizer.primeFactors(9), Arrays.asList(3,3));
  }
  @Test
  void itReturnsTheRightListForTen(){
    Factorizer factorizer = new Factorizer();
    assertEquals(factorizer.primeFactors(10), Arrays.asList(2,5));
  }

}

