package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384828 G.f. A(x) satisfies 1/x^71 = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+16).
 * @author Gregory Morse
 */
public class A384828 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384828() {
    super(1, 8, 0, 1);
  }
}
