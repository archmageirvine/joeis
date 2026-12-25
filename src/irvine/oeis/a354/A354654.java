package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354654 G.f. A(x) satisfies: -4 = Sum_{n=-oo..oo}  (-1)^n * x^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354654 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354654() {
    super(0, Kind.SIGNED_TRIANGULAR, 5, 0, 4);
  }
}
