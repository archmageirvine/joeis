package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363184 Expansion of g.f. A(x) satisfying 4 = Sum_{n=-oo..+oo} (-1)^n * x^n * (4*A(x) + x^(2*n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363184 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363184() {
    super(4, 2, 1);
  }
}
