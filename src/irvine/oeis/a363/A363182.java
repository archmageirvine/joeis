package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363182 Expansion of g.f. A(x) satisfying 2 = Sum_{n=-oo..+oo} (-1)^n * x^n * (2*A(x) + x^(2*n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363182 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363182() {
    super(2, 2, 1);
  }
}
