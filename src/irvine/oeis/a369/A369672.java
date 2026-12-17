package irvine.oeis.a369;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A369672 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n - 4*A(x))^n = theta_3(x).
 * @author Gregory Morse
 */
public class A369672 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A369672() {
    super(-4, true, 2, false);
  }
}
