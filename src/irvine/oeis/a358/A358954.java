package irvine.oeis.a358;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A358954 a(n) = coefficient of x^n in A(x) such that: 0 = Sum_{n=-oo..+oo} x^(4*n) * (x^n - 2*A(x))^(5*n+1).
 * @author Gregory Morse
 */
public class A358954 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A358954() {
    super(4, false);
  }
}
