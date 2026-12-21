package irvine.oeis.a357;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A357163 Coefficients in the power series A(x) such that: A(x)^3 = Sum_{n=-oo..+oo} x^(3*n+2) * (1 - x^(n-1))^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357163 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A357163() {
    super(3, 1, 3, 1);
  }
}
