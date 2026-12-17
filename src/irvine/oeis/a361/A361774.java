package irvine.oeis.a361;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A361774 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - (-x)^n)^(4*n-1).
 * @author Gregory Morse
 */
public class A361774 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A361774() {
    super(2, 4, -1, true, 1, false);
  }
}
