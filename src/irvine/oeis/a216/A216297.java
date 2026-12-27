package irvine.oeis.a216;

import irvine.oeis.prime.PrimeDecadePattern;

/**
 * A216297 Values of k such that 10k + 7 is the only prime between 10k and 10k + 9.
 * @author Gregory Morse
 */
public class A216297 extends PrimeDecadePattern {

  @Override
  protected boolean accept(final long base, final int mask) {
    return mask == ((1 << 7));
  }
}
