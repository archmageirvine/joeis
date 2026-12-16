package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A355354 G.f. A(x) satisfies: 4*x = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A355354 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A355354() {
    super(1, 4, 1, 0);
  }
}
