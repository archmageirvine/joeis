package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363108 Expansion of g.f. A(x) satisfying 3 = Sum_{n=-oo..+oo} (-1)^n * x^(2*n) * (3*A(x) + x^(n-2))^(n+1).
 * @author Gregory Morse
 */
public class A363108 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363108() {
    super(3, 1, 2);
  }
}
