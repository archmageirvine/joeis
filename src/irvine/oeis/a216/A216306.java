package irvine.oeis.a216;

import irvine.oeis.prime.PrimeDecadePattern;

/**
 * A216306 Values of k such that 10*k+3 and 10*k+7 alone are prime between 10*k and 10*k+9.
 * @author Gregory Morse
 */
public class A216306 extends PrimeDecadePattern {

  @Override
  protected boolean accept(final long base, final int mask) {
    return mask == ((1 << 3) | (1 << 7));
  }
}
