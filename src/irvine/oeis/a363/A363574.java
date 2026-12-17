package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363574 Expansion of g.f. A(x) satisfying theta_4(x) = Sum_{n=-oo..+oo} x^n * (2*A(x) - x^n)^(n-1) where theta_4(x) = Sum_{n=-oo..+oo} (-1)^n * x^(n^2) is a Jacobi theta function.
 * @author Gregory Morse
 */
public class A363574 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363574() {
    super(2, 1, -1, false, 1, true);
  }
}
