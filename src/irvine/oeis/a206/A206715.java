package irvine.oeis.a206;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A206715 Numbers matched to polynomials divisible by x^2+1.
 * @author Gregory Morse
 */
public class A206715 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A206715() {
    super(false, Test.IMAGINARY, 5, 1);
  }
}
