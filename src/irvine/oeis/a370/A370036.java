package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370036 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 6*A(x))^n = 1 - 4*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370036 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370036() {
    super(-6, false, -4, false);
  }
}
