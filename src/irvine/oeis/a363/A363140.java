package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363140 Expansion of g.f. A(x) satisfying 2 = Sum_{n=-oo..+oo} (-1)^n * x^n * (A(x) + x^(2*n))^(2*n+1).
 * @author Gregory Morse
 */
public class A363140 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363140() {
    super(1, 2, 2, true);
  }
}
