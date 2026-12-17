package irvine.oeis.a355;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A355866 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * (x^n - A(x))^(3*n+1).
 * @author Gregory Morse
 */
public class A355866 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A355866() {
    super(-1, 1, 3, false);
  }
}
