package irvine.oeis.a133;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A133559 Primes which have a partition as the sum of squares of five consecutive primes.
 * @author Gregory Morse
 */
public class A133559 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A133559() {
    super(5, 2, 0, 0, Mode.PRIME);
  }
}
