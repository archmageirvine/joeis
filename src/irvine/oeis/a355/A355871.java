package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitPartialThetaSequence;

/**
 * A355871 G.f. A(x) satisfies: 2 = Sum_{n=-oo..+oo} x^(n*(n+1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A355871 extends ImplicitPartialThetaSequence {

  /** Construct the sequence. */
  public A355871() {
    super(Kind.RECIPROCAL_PAIR);
  }
}
