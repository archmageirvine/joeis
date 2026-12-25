package irvine.oeis.a207;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A207191 Numbers that match even polynomials among the monic polynomials over {-1,0,1}, ordered as at A206821.
 * @author Gregory Morse
 */
public class A207191 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A207191() {
    super(true, Test.EVEN, 1, 1);
  }
}
