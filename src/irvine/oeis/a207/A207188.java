package irvine.oeis.a207;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A207188 Numbers matching polynomials y(k,x) that have x as a factor; see Comments.
 * @author Gregory Morse
 */
public class A207188 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A207188() {
    super(true, Test.ZERO, 1, 1);
  }
}
