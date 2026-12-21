package irvine.oeis.a357;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A357161 Coefficients in the power series A(x) such that: A(x) = Sum_{n=-oo..+oo} x^(3*n+2) * (1 - x^(n-1))^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357161 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A357161() {
    super(3, 1, 1, 1);
  }
}
