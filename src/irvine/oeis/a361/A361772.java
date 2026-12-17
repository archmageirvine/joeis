package irvine.oeis.a361;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A361772 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - (-x)^n)^(2*n-1).
 * @author Gregory Morse
 */
public class A361772 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A361772() {
    super(2, 2, -1, true, 1, false);
  }
}
