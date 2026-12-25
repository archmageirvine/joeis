package irvine.oeis.a380;

import irvine.oeis.gf.ImplicitBilateralPowerSeries;

/**
 * A380682 G.f. A(x) satisfies 3*x = Sum_{n=-oo..+oo} (-1)^n * x^(3*n) * (A(x) + x^n)^(3*n) with A(0) = 1.
 * @author Gregory Morse
 */
public class A380682 extends ImplicitBilateralPowerSeries {
  /** Construct the sequence. */
  public A380682() {
    super(Form.PARAMETER, 3);
  }
}
