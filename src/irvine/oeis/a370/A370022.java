package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370022 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 2*A(x))^n = 1 + 4*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370022 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370022() {
    super(2, true, 4, true);
  }
}
