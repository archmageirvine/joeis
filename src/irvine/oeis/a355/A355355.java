package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A355355 G.f. A(x) satisfies: 5*x = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A355355 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A355355() {
    super(1, 5, 1, 0);
  }
}
