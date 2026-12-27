package irvine.oeis.a215;

import irvine.oeis.prime.PrimeResiduePattern;

/**
 * A215607 Primes p such that four consecutive primes starting with p are congruent to {1,2,3,4} (mod 5).
 * @author Gregory Morse
 */
public class A215607 extends PrimeResiduePattern {

  /** Construct the sequence. */
  public A215607() {
    super(1, 5, 1, 2, 3, 4);
  }
}
