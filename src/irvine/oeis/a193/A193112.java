package irvine.oeis.a193;

import irvine.oeis.gf.ImplicitPartialThetaSequence;

/**
 * A193112 G.f. satisfies: 1 = Sum_{n&gt;=0} (-x)^(n*(n+1)/2) * A(x)^(2*n+1).
 * @author Gregory Morse
 */
public class A193112 extends ImplicitPartialThetaSequence {

  /** Construct the sequence. */
  public A193112() {
    super(Kind.PARTIAL, 2);
  }
}
