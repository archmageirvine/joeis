package irvine.oeis.a363;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A363104 Expansion of g.f. A(x) satisfying 4 = Sum_{n=-oo..+oo} (-x)^n * (4*A(x) + x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363104 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A363104() {
    super(4, 1, 1);
  }
}
