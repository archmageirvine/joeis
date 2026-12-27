package irvine.oeis.a216;

import irvine.oeis.prime.PrimeDecadePattern;

/**
 * A216329 Decades whose prime pattern is the same as the prime pattern in the next decade, with at least one prime.
 * @author Gregory Morse
 */
public class A216329 extends PrimeDecadePattern {

  @Override
  protected boolean accept(final long base, final int mask) {
    return mask != 0 && mask == pattern(base + 10);
  }
}
