package irvine.oeis.a355;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A355865 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * (x^n - (-1)^n*2*A(x))^(2*n+1).
 * @author Gregory Morse
 */
public class A355865 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A355865() {
    super(1, true);
  }
}
