package irvine.oeis.a193;

import irvine.oeis.gf.ImplicitPartialThetaSequence;

/**
 * A193113 G.f. satisfies: 1 = Sum_{n&gt;=0} (-x)^(n*(n+1)/2) * A(x)^(3*n+1).
 * @author Gregory Morse
 */
public class A193113 extends ImplicitPartialThetaSequence {

  /** Construct the sequence. */
  public A193113() {
    super(Kind.PARTIAL, 3);
  }
}
