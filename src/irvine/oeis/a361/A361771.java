package irvine.oeis.a361;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A361771 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - (-x)^n)^(n-1).
 * @author Gregory Morse
 */
public class A361771 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A361771() {
    super(2, 1, -1, true, 1, false);
  }
}
