package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354662 G.f. A(x) satisfies: 2 = Sum_{n=-oo..+oo}  (-x)^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354662 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354662() {
    super(0, Kind.ALTERNATING_ARGUMENT, 1, 0, 2);
  }
}
