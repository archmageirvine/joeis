package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363105 Expansion of g.f. A(x) satisfying 5 = Sum_{n=-oo..+oo} (-x)^n * (5*A(x) + x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363105 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363105() {
    super(5, 1, 1);
  }
}
