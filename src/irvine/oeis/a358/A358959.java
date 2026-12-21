package irvine.oeis.a358;

import irvine.oeis.gf.BilateralPowerSum;

/**
 * A358959 a(n) = coefficient of x^n in A(x) such that: 0 = Sum_{n=-oo..+oo} x^(9*n) * (x^n - 2*A(x))^(10*n+1).
 * @author Gregory Morse
 */
public class A358959 extends BilateralPowerSum {

  /** Construct the sequence. */
  public A358959() {
    super(9, false);
  }
}
