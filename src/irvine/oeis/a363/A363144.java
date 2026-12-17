package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363144 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} (-1)^n * x^n * (A(x) + x^(4*n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363144 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363144() {
    super(1, 4, 1);
  }
}
