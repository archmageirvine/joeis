package irvine.oeis.a358;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A358952 a(n) = coefficient of x^n in A(x) such that: 0 = Sum_{n=-oo..+oo} x^(2*n) * (x^n - 2*A(x))^(3*n+1).
 * @author Gregory Morse
 */
public class A358952 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A358952() {
    super(2, false);
  }
}
