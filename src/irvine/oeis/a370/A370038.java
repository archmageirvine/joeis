package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370038 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 8*A(x))^n = 1 - 6*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370038 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370038() {
    super(-8, false, -6, false);
  }
}
