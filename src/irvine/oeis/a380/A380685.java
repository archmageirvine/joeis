package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380685 G.f. A(x) satisfies 11*x = Sum_{n=-oo..+oo} (-1)^n * x^(11*n) * (A(x) + x^n)^(11*n) with A(0) = 1.
 * @author Gregory Morse
 */
public class A380685 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380685() {
    super(Form.PARAMETER, 11);
  }
}
