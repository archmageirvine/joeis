package irvine.oeis.a361;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A361052 Expansion of g.f. A(x) satisfying 4/x = Sum_{n=-oo..+oo} x^(n*(3*n+1)/2) * (A(x)^(3*n) - 1/A(x)^(3*n+1)).
 * @author Gregory Morse
 */
public class A361052 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A361052() {
    super(4, -1);
  }
}
