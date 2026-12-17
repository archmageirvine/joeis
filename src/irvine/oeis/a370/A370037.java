package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370037 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 7*A(x))^n = 1 - 5*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370037 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370037() {
    super(-7, false, -5, false);
  }
}
