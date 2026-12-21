package irvine.oeis.a381;

import irvine.oeis.a340.A340609;

/**
 * A381542 Numbers &gt; 1 whose greatest prime index equals their greatest prime multiplicity.
 * @author Gregory Morse
 */
public class A381542 extends A340609 {

  @Override
  protected boolean accept(final int k, final int omega, final int maxExponent) {
    return maxExponent == k;
  }
}
