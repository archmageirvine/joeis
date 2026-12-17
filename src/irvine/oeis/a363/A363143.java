package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363143 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} (-1)^n * x^n * (A(x) + x^(3*n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363143 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363143() {
    super(1, 3, 1);
  }
}
