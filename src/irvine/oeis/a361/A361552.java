package irvine.oeis.a361;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A361552 Expansion of g.f. A(x) satisfying 2*x = Sum_{n=-oo..+oo} x^(n*(3*n+1)/2) * (A(x)^(3*n) - 1/A(x)^(3*n+1)).
 * @author Gregory Morse
 */
public class A361552 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A361552() {
    super(2, 1);
  }
}
