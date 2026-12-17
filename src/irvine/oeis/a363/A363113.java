package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363113 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - x^n)^(3*n-1).
 * @author Gregory Morse
 */
public class A363113 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363113() {
    super(2, 3, -1, false, 1, false);
  }
}
