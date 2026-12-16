package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A355362 G.f. A(x) satisfies: 2*x*A(x) = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A355362 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A355362() {
    super(1, 2, 1, 1);
  }
}
