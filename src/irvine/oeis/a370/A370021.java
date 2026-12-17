package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370021 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + A(x))^n = 1 + 3*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370021 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370021() {
    super(1, true, 3, true);
  }
}
