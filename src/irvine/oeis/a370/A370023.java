package irvine.oeis.a370;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A370023 Expansion of g.f. A(x) satisfying Sum_{n=-oo..+oo} (-1)^n * (x^n + 3*A(x))^n = 1 + 5*Sum_{n&gt;=1} (-1)^n * x^(n^2).
 * @author Gregory Morse
 */
public class A370023 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A370023() {
    super(3, true, 5, true);
  }
}
