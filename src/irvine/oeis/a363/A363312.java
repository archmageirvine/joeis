package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363312 Expansion of g.f. A(x) satisfying 1/2 = Sum_{n=-oo..+oo} x^n * (A(x) - x^n)^(n-1), with a(0) = 3.
 * @author Gregory Morse
 */
public class A363312 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363312() {
    super(1, 1, -1, false, 3, false);
  }
}
