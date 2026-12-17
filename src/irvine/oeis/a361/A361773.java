package irvine.oeis.a361;

import irvine.oeis.gf.BilateralBinomialSeries;

/**
 * A361773 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - (-x)^n)^(3*n-1).
 * @author Gregory Morse
 */
public class A361773 extends BilateralBinomialSeries {

  /** Construct the sequence. */
  public A361773() {
    super(2, 3, -1, true, 1, false);
  }
}
