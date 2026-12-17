package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370027 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 7*A(x))^n = 1 + 9*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370027 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370027() {
    super(7, true, 9, true);
  }
}
