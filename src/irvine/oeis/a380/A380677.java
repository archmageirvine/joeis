package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380677 G.f. A(x) satisfies 1 = Sum_{n=-oo..+oo} x^(2*n) * (x^n - A(x))^(3*n+1).
 * @author Gregory Morse
 */
public class A380677 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380677() {
    super(Form.DIFFERENCE, 0);
  }
}
