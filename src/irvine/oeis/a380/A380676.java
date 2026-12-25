package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380676 G.f. A(x) satisfies 2 = Sum_{n=-oo..+oo} (-1)^n * x^n * (A(x) + x^n)^(3*n+1).
 * @author Gregory Morse
 */
public class A380676 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380676() {
    super(Form.ALTERNATING, 0);
  }
}
