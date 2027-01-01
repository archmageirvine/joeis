package irvine.oeis.a189;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A189571 Smallest of nine consecutive primes whose sum is a prime.
 * @author Gregory Morse
 */
public class A189571 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A189571() {
    super(9, 1, 0, 1, Mode.PRIME);
  }
}
