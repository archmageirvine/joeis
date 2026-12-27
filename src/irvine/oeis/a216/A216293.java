package irvine.oeis.a216;

import irvine.oeis.prime.PrimeDecadePattern;

/**
 * A216293 Values of k such that there are exactly two primes between 10k and 10k + 9.
 * @author Gregory Morse
 */
public class A216293 extends PrimeDecadePattern {

  @Override
  protected boolean accept(final long base, final int mask) {
    return Integer.bitCount(mask) == 2;
  }
}
