package irvine.oeis.a358;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A358957 a(n) = coefficient of x^n in A(x) such that: 0 = Sum_{n=-oo..+oo} x^(7*n) * (x^n - 2*A(x))^(8*n+1).
 * @author Gregory Morse
 */
public class A358957 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A358957() {
    super(7, false);
  }
}
