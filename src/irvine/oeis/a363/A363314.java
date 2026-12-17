package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363314 Expansion of g.f. A(x) satisfying 1/4 = Sum_{n=-oo..+oo} x^n * (A(x) - x^n)^(n-1), with a(0) = 5.
 * @author Gregory Morse
 */
public class A363314 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363314() {
    super(1, 1, -1, false, 5, false);
  }
}
