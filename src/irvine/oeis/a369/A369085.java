package irvine.oeis.a369;

import irvine.oeis.gf.ImplicitPartialThetaSequence;

/**
 * A369085 Expansion of g.f. A(x) satisfying -x = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n-1)/2) * A(x)^(n^2).
 * @author Gregory Morse
 */
public class A369085 extends ImplicitPartialThetaSequence {

  /** Construct the sequence. */
  public A369085() {
    super(Kind.SQUARE_SIGNED);
  }
}
