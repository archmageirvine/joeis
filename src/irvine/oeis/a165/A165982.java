package irvine.oeis.a165;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A165982 Primes that are 4 plus the sum of three consecutive primes.
 * @author Gregory Morse
 */
public class A165982 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A165982() {
    super(3, 1, 4, 0, Mode.PRIME);
  }
}
