package irvine.oeis.a360;

import irvine.oeis.prime.PrimeResiduePattern;

/**
 * A360188 Primes p such that the six consecutive primes starting at p are congruent to 1,2,4,5,7,8 (mod 9) in that order.
 * @author Gregory Morse
 */
public class A360188 extends PrimeResiduePattern {

  /** Construct the sequence. */
  public A360188() {
    super(1, 9, 1, 2, 4, 5, 7, 8);
  }
}
