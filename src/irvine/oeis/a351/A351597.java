package irvine.oeis.a351;

import irvine.oeis.prime.PrimeResiduePattern;

/**
 * A351597 Primes p such that the 6 consecutive primes starting with p are congruent to 11, 13, 17, 19, 23, 29 (modulo 30) in this order.
 * @author Gregory Morse
 */
public class A351597 extends PrimeResiduePattern {

  /** Construct the sequence. */
  public A351597() {
    super(1, 30, 11, 13, 17, 19, 23, 29);
  }
}
