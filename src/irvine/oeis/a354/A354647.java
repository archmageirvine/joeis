package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354647 G.f. A(x) satisfies: -x^2 = Sum_{n=-oo..oo} (-1)^n * x^(n*(n+1)/2) * A(x)^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354647 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354647() {
    super(0, Kind.SIGNED_TRIANGULAR, 1, 2, 1);
  }
}
