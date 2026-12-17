package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370025 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 5*A(x))^n = 1 + 7*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370025 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370025() {
    super(5, true, 7, true);
  }
}
