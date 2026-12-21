package irvine.oeis.a355;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A355153 G.f. A(x) satisfies: 0 = Sum_{n=-oo..+oo} x^(n*(n+1)/2) * (x^n - (-1)^n*2*A(x))^(n+1).
 * @author Gregory Morse
 */
public class A355153 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A355153() {
    super(0, true);
  }
}
