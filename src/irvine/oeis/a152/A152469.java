package irvine.oeis.a152;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A152469 Second smallest of three consecutive primes whose sum is a prime.
 * @author Gregory Morse
 */
public class A152469 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A152469() {
    super(3, 1, 0, 2, Mode.PRIME);
  }
}
