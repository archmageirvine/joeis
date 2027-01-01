package irvine.oeis.a180;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A180950 Smallest prime such that the sum of successive 11 primes is a prime.
 * @author Gregory Morse
 */
public class A180950 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A180950() {
    super(11, 1, 0, 1, Mode.PRIME);
  }
}
