package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354664 G.f. A(x) satisfies: 4 = Sum_{n=-oo..oo}  (-x)^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354664 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354664() {
    super(0, Kind.ALTERNATING_ARGUMENT, 3, 0, 4);
  }
}
