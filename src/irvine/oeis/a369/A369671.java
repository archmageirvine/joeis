package irvine.oeis.a369;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A369671 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 4*A(x))^n = theta_4(x).
 * @author Gregory Morse
 */
public class A369671 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A369671() {
    super(-4, false, 2, true);
  }
}
