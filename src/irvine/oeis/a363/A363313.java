package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363313 Expansion of g.f. A(x) satisfying 1/3 = Sum_{n=-oo..+oo} x^n * (A(x) - x^n)^(n-1), with a(0) = 4.
 * @author Gregory Morse
 */
public class A363313 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363313() {
    super(1, 1, -1, false, 4, false);
  }
}
