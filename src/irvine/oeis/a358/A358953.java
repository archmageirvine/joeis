package irvine.oeis.a358;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A358953 a(n) = coefficient of x^n in A(x) such that: 0 = Sum_{n=-oo..+oo} x^(3*n) * (x^n - 2*A(x))^(4*n+1).
 * @author Gregory Morse
 */
public class A358953 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A358953() {
    super(3, false);
  }
}
