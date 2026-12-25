package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354663 G.f. A(x) satisfies: 3 = Sum_{n=-oo..oo}  (-x)^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354663 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354663() {
    super(0, Kind.ALTERNATING_ARGUMENT, 2, 0, 3);
  }
}
