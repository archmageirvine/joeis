package irvine.oeis.a207;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A207187 Numbers matching polynomials y(k,x) that have x+1 as a factor; see Comments.
 * @author Gregory Morse
 */
public class A207187 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A207187() {
    super(true, Test.MINUS_ONE, 1, 1);
  }
}
