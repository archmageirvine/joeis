package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363109 Expansion of g.f. A(x) satisfying 4 = Sum_{n=-oo..+oo} (-1)^n * x^(2*n) * (4*A(x) + x^(n-2))^(n+1).
 * @author Gregory Morse
 */
public class A363109 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363109() {
    super(4, 1, 2);
  }
}
