package irvine.oeis.a356;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A356783 Coefficients in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} x^(2*n+1) * (1 - x^n)^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A356783 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A356783() {
    super(2, 1, 0, 1);
  }
}
