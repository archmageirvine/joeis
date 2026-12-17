package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370042 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 10*A(x))^n = 1 + 12*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370042 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370042() {
    super(10, true, 12, true);
  }
}
