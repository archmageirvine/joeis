package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380681 G.f. A(x) satisfies 2*x = Sum_{n=-oo..+oo} (-1)^n * x^(2*n) * (A(x) + x^n)^(2*n) with A(0) = 1.
 * @author Gregory Morse
 */
public class A380681 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380681() {
    super(Form.PARAMETER, 2);
  }
}
