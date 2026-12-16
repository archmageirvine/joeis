package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A355353 G.f. A(x) satisfies: 3*x = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A355353 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A355353() {
    super(1, 3, 1, 0);
  }
}
