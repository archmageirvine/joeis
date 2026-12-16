package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A355357 G.f. A(x) satisfies: x = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)) * A(x)^n.
 * @author Gregory Morse
 */
public class A355357 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A355357() {
    super(2, 1, 1, 0);
  }
}
