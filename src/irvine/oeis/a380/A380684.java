package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380684 G.f. A(x) satisfies 7*x = Sum_{n=-oo..+oo} (-1)^n * x^(7*n) * (A(x) + x^n)^(7*n) with A(0) = 1.
 * @author Gregory Morse
 */
public class A380684 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380684() {
    super(Form.PARAMETER, 7);
  }
}
