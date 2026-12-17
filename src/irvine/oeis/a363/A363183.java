package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363183 Expansion of g.f. A(x) satisfying 3 = Sum_{n=-oo..+oo} (-1)^n * x^n * (3*A(x) + x^(2*n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363183 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363183() {
    super(3, 2, 1);
  }
}
