package irvine.oeis.a207;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A207190 Numbers matching polynomials y(k,x) that have x^2 + 1 as a factor; see Comments.
 * @author Gregory Morse
 */
public class A207190 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A207190() {
    super(true, Test.IMAGINARY, 1, 1);
  }
}
