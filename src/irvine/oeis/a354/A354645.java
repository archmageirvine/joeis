package irvine.oeis.a354;

import irvine.oeis.gf.ImplicitThetaSequence;

/**
 * A354645 G.f. A(x) satisfies: -x = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n-1)/2) * A(x)^n.
 * @author Gregory Morse
 */
public class A354645 extends ImplicitThetaSequence {

  /** Construct the sequence. */
  public A354645() {
    super(0, Kind.SIGNED_LINEAR, 1, 1, 1);
  }
}
