package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370034 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 4*A(x))^n = 1 - 2*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370034 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370034() {
    super(-4, false, -2, false);
  }
}
