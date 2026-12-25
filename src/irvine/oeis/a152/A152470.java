package irvine.oeis.a152;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A152470 Largest of three consecutive primes whose sum is a prime.
 * @author Gregory Morse
 */
public class A152470 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A152470() {
    super(3, 1, 0, 3, Mode.PRIME);
  }
}
