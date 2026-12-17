package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370035 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (x^n - 5*A(x))^n = 1 - 3*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370035 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370035() {
    super(-5, false, -3, false);
  }
}
