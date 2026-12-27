package irvine.oeis.a216;

import irvine.oeis.prime.PrimeDecadePattern;

/**
 * A216295 Values of k such that 10k + 1 is the only prime between 10k and 10k + 9.
 * @author Gregory Morse
 */
public class A216295 extends PrimeDecadePattern {

  @Override
  protected boolean accept(final long base, final int mask) {
    return mask == ((1 << 1));
  }
}
