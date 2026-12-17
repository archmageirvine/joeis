package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370028 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 8*A(x))^n = 1 + 10*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370028 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370028() {
    super(8, true, 10, true);
  }
}
