package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363103 Expansion of g.f. A(x) satisfying 1/3 = Sum_{n=-oo..+oo} x^n * (2*A(x) + (-x)^n)^(3*n-1).
 * @author Gregory Morse
 */
public class A363103 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363103() {
    super(2, 3, 1, true, 1, false);
  }
}
