package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354661 G.f. A(x) satisfies: 1 = Sum_{n=-oo..oo}  (-x)^(n*(n+1)/2) * A(x)^(n*(n-1)/2), with A(0) = 0.
 * @author Gregory Morse
 */
public class A354661 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354661() {
    super(1, Kind.ALTERNATING_ARGUMENT, 1, 0, 1);
  }
}
