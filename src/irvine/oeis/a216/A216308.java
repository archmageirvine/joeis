package irvine.oeis.a216;

import irvine.oeis.prime.PrimeDecadePattern;

/**
 * A216308 Values of k such that 10*k+7 and 10*k+9 are the only primes between 10*k and 10*k+9.
 * @author Gregory Morse
 */
public class A216308 extends PrimeDecadePattern {

  @Override
  protected boolean accept(final long base, final int mask) {
    return mask == ((1 << 7) | (1 << 9));
  }
}
