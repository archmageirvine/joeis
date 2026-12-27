package irvine.oeis.a354;

import irvine.oeis.prime.PrimeResiduePattern;

/**
 * A354177 Numbers m such that the four consecutive primes starting at m are congruent to {2, 3, 5, 7} (mod 11).
 * @author Gregory Morse
 */
public class A354177 extends PrimeResiduePattern {

  /** Construct the sequence. */
  public A354177() {
    super(1, 11, 2, 3, 5, 7);
  }
}
