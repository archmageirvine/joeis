package irvine.oeis.a152;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A152468 Smallest of five consecutive primes whose sum is a prime.
 * @author Gregory Morse
 */
public class A152468 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A152468() {
    super(5, 1, 0, 1, Mode.PRIME);
  }
}
