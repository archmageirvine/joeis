package irvine.oeis.a385;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A385909 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * (x^(2*n) - A(x))^(3*n+1).
 * @author Gregory Morse
 */
public class A385909 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A385909() {
    super(-1, 2, 3, false);
  }
}
