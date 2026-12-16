package irvine.oeis.a357;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A357207 Coefficients in the power series A(x) such that: x*A(x)^3 = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A357207 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A357207() {
    super(1, 1, 1, 3);
  }
}
