package irvine.oeis.a357;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A357226 Coefficients in the power series A(x) such that: x*A(x)^6 = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)) * A(x)^n.
 * @author Gregory Morse
 */
public class A357226 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A357226() {
    super(2, 1, 1, 6);
  }
}
