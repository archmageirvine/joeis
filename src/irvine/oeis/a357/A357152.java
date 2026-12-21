package irvine.oeis.a357;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A357152 Coefficients in the power series A(x) such that: A(x)^2 = Sum_{n=-oo..+oo} x^(2*n+1) * (1 - x^n)^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357152 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A357152() {
    super(2, 1, 2, 1);
  }
}
