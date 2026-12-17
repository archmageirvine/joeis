package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370029 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 9*A(x))^n = 1 + 11*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370029 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370029() {
    super(9, true, 11, true);
  }
}
