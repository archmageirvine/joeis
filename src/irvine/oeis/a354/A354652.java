package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354652 G.f. A(x) satisfies: -2 = Sum_{n=-oo..oo}  (-1)^n * x^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354652 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354652() {
    super(0, Kind.SIGNED_TRIANGULAR, 3, 0, 2);
  }
}
