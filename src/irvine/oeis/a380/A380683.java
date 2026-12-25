package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380683 G.f. A(x) satisfies 5*x = Sum_{n=-oo..+oo} (-1)^n * x^(5*n) * (A(x) + x^n)^(5*n) with A(0) = 1.
 * @author Gregory Morse
 */
public class A380683 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380683() {
    super(Form.PARAMETER, 5);
  }
}
