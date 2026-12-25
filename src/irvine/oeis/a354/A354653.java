package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354653 G.f. A(x) satisfies: -3 = Sum_{n=-oo..oo}  (-1)^n * x^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354653 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354653() {
    super(0, Kind.SIGNED_TRIANGULAR, 4, 0, 3);
  }
}
