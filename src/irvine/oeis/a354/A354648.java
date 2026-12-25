package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354648 G.f. A(x) satisfies: -x^3 = Sum_{n=-oo..oo}  (-1)^n * x^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354648 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354648() {
    super(0, Kind.SIGNED_TRIANGULAR, 1, 3, 1);
  }
}
