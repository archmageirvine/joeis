package irvine.oeis.a357;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A357206 Coefficients in the power series A(x) such that: x*A(x)^2 = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A357206 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A357206() {
    super(1, 1, 1, 2);
  }
}
