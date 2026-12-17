package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370026 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 6*A(x))^n = 1 + 8*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370026 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370026() {
    super(6, true, 8, true);
  }
}
