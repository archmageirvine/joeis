package irvine.oeis.a133;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A133557 Numbers k for which the sum of squares of five consecutive primes starting with prime(k) is prime (A133559).
 * @author Gregory Morse
 */
public class A133557 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A133557() {
    super(5, 2, 0, -1, Mode.PRIME);
  }
}
