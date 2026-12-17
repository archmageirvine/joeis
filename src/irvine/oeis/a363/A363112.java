package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363112 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - x^n)^(2*n-1).
 * @author Gregory Morse
 */
public class A363112 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363112() {
    super(2, 2, -1, false, 1, false);
  }
}
