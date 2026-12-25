package irvine.oeis.a355;

import irvine.oeis.gf.ImplicitPartialThetaSequence;

/**
 * A355349 G.f. A(x) satisfies: 2 = Sum_{n=-oo..+oo} (-x)^(n*(n-1)/2) * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A355349 extends ImplicitPartialThetaSequence {

  /** Construct the sequence. */
  public A355349() {
    super(Kind.SQUARE_ALTERNATING);
  }
}
