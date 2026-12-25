package irvine.oeis.a207;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A207189 Numbers matching polynomials y(k,x) that have x-1 as a factor; see Comments.
 * @author Gregory Morse
 */
public class A207189 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A207189() {
    super(true, Test.ONE, 1, 1);
  }
}
