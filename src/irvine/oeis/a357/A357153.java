package irvine.oeis.a357;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A357153 Coefficients in the power series A(x) such that: A(x)^3 = Sum_{n=-oo..+oo} x^(2*n+1) * (1 - x^n)^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357153 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A357153() {
    super(2, 1, 3, 1);
  }
}
