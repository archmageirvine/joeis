package irvine.oeis.a165;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A165985 Primes that are 8 plus the sum of three consecutive primes.
 * @author Gregory Morse
 */
public class A165985 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A165985() {
    super(3, 1, 8, 0, Mode.PRIME);
  }
}
