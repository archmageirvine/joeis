package irvine.oeis.a357;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A357155 Coefficients in the power series A(x) such that: A(x)^5 = Sum_{n=-oo..+oo} x^(2*n+1) * (1 - x^n)^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357155 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A357155() {
    super(2, 1, 5, 1);
  }
}
