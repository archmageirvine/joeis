package irvine.oeis.a207;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A207192 Numbers that match odd polynomials among the monic polynomials over {-1,0,1}, ordered as at A206821.
 * @author Gregory Morse
 */
public class A207192 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A207192() {
    super(true, Test.ODD, 1, 1);
  }
}
