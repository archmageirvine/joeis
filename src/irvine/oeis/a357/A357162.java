package irvine.oeis.a357;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A357162 Coefficients in the power series A(x) such that: A(x)^2 = Sum_{n=-oo..+oo} x^(3*n+2) * (1 - x^(n-1))^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357162 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A357162() {
    super(3, 1, 2, 1);
  }
}
