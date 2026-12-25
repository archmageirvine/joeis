package irvine.oeis.a133;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A133560 Primes which have a partition as the sum of squares of seven consecutive primes.
 * @author Gregory Morse
 */
public class A133560 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A133560() {
    super(7, 2, 0, 0, Mode.PRIME);
  }
}
