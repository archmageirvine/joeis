package irvine.oeis.a206;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A206717 Numbers matched to polynomials divisible by x^2+x+1.
 * @author Gregory Morse
 */
public class A206717 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A206717() {
    super(false, Test.CUBIC_ROOT, 7, 1);
  }
}
