package irvine.oeis.a229;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A229059 Smallest of 13 consecutive primes whose sum is a prime.
 * @author Gregory Morse
 */
public class A229059 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A229059() {
    super(13, 1, 0, 1, Mode.PRIME);
  }
}
