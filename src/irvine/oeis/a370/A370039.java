package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370039 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 9*A(x))^n = 1 - 7*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370039 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370039() {
    super(-9, false, -7, false);
  }
}
