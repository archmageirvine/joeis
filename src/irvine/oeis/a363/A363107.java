package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363107 Expansion of g.f. A(x) satisfying 2 = Sum_{n=-oo..+oo} (-1)^n * x^(2*n) * (2*A(x) + x^(n-2))^(n+1).
 * @author Gregory Morse
 */
public class A363107 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363107() {
    super(2, 1, 2);
  }
}
