package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380712 G.f. A(x) satisfies 1/2 = Sum_{n=-oo..+oo} (-1)^(n-1) * x^(2*n) * (A(x) + x^n)^(n-1).
 * @author Gregory Morse
 */
public class A380712 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380712() {
    super(Form.RECIPROCAL, 0);
  }
}
