package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363185 Expansion of g.f. A(x) satisfying 5 = Sum_{n=-oo..+oo} (-1)^n * x^n * (5*A(x) + x^(2*n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363185 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363185() {
    super(5, 2, 1);
  }
}
