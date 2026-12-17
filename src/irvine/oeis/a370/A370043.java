package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370043 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 10*A(x))^n = 1 - 8*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370043 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370043() {
    super(-10, false, -8, false);
  }
}
