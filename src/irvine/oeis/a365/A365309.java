package irvine.oeis.a365;

import irvine.oeis.prime.PrimeResiduePattern;

/**
 * A365309 Primes p such that the six consecutive primes starting with p are congruent to {6, 5, 4, 3, 2, 1} (mod 7).
 * @author Gregory Morse
 */
public class A365309 extends PrimeResiduePattern {

  /** Construct the sequence. */
  public A365309() {
    super(1, 7, 6, 5, 4, 3, 2, 1);
  }
}
