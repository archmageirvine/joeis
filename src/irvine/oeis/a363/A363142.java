package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363142 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} (-1)^n * x^n * (A(x) + x^(2*n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363142 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363142() {
    super(1, 2, 1);
  }
}
