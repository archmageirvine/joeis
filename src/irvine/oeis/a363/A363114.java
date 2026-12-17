package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363114 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - x^n)^(4*n-1).
 * @author Gregory Morse
 */
public class A363114 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363114() {
    super(2, 4, -1, false, 1, false);
  }
}
