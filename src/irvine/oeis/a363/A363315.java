package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363315 Expansion of g.f. A(x) satisfying 1/5 = Sum_{n=-oo..+oo} x^n * (A(x) - x^n)^(n-1), with a(0) = 6.
 * @author Gregory Morse
 */
public class A363315 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363315() {
    super(1, 1, -1, false, 6, false);
  }
}
