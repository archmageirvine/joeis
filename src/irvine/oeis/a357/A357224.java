package irvine.oeis.a357;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A357224 Coefficients in the power series A(x) such that: x*A(x)^4 = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)) * A(x)^n.
 * @author Gregory Morse
 */
public class A357224 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A357224() {
    super(2, 1, 1, 4);
  }
}
