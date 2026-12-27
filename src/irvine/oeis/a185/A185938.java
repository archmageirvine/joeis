package irvine.oeis.a185;

import irvine.oeis.prime.PrimeResiduePattern;

/**
 * A185938 First of a run of 3 or more consecutive primes which are congruent to 2 (mod 3).
 * @author Gregory Morse
 */
public class A185938 extends PrimeResiduePattern {

  /** Construct the sequence. */
  public A185938() {
    super(1, 3, 2, 2, 2);
  }
}
