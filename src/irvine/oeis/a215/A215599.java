package irvine.oeis.a215;

import irvine.oeis.prime.PrimeResiduePattern;

/**
 * A215599 Primes p such that six consecutive primes starting with p are congruent to {1,2,3,4,5,6} (mod 7).
 * @author Gregory Morse
 */
public class A215599 extends PrimeResiduePattern {

  /** Construct the sequence. */
  public A215599() {
    super(1, 7, 1, 2, 3, 4, 5, 6);
  }
}
