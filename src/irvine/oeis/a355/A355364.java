package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A355364 G.f. A(x) satisfies: x^2*A(x) = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A355364 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A355364() {
    super(1, 1, 2, 1);
  }
}
