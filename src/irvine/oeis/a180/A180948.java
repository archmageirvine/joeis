package irvine.oeis.a180;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A180948 Smallest of seven (7) consecutive primes whose sum is a prime.
 * @author Gregory Morse
 */
public class A180948 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A180948() {
    super(7, 1, 0, 1, Mode.PRIME);
  }
}
