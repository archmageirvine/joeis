package irvine.oeis.a357;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A357160 Coefficients in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} x^(3*n+2) * (1 - x^(n-1))^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357160 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A357160() {
    super(3, 1, 0, 1);
  }
}
