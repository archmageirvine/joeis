package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380686 G.f. A(x) satisfies 13*x = Sum_{n=-oo..+oo} (-1)^n * x^(13*n) * (A(x) + x^n)^(13*n) with A(0) = 1.
 * @author Gregory Morse
 */
public class A380686 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380686() {
    super(Form.PARAMETER, 13);
  }
}
