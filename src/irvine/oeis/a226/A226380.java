package irvine.oeis.a226;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A226380 Smallest of 101 consecutive primes whose sum is prime.
 * @author Gregory Morse
 */
public class A226380 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A226380() {
    super(101, 1, 0, 1, Mode.PRIME);
  }
}
