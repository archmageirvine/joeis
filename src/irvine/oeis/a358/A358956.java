package irvine.oeis.a358;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A358956 a(n) = coefficient of x^n in A(x) such that: 0 = Sum_{n=-oo..+oo} x^(6*n) * (x^n - 2*A(x))^(7*n+1).
 * @author Gregory Morse
 */
public class A358956 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A358956() {
    super(6, false);
  }
}
