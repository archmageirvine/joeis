package irvine.oeis.a216;

import irvine.oeis.prime.PrimeDecadePattern;

/**
 * A216305 Values of k such that 10*k+1 and 10*k+9 alone are prime between 10*k and 10*k+9.
 * @author Gregory Morse
 */
public class A216305 extends PrimeDecadePattern {

  @Override
  protected boolean accept(final long base, final int mask) {
    return mask == ((1 << 1) | (1 << 9));
  }
}
