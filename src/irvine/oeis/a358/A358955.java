package irvine.oeis.a358;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A358955 a(n) = coefficient of x^n in A(x) such that: 0 = Sum_{n=-oo..+oo} x^(5*n) * (x^n - 2*A(x))^(6*n+1).
 * @author Gregory Morse
 */
public class A358955 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A358955() {
    super(5, false);
  }
}
