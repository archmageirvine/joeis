package irvine.oeis.a193;

import irvine.oeis.gf.ImplicitPartialThetaSequence;

/**
 * A193111 G.f. satisfies: 1 = Sum_{n&gt;=0} (-x)^(n*(n+1)/2) * A(x)^(n+1).
 * @author Gregory Morse
 */
public class A193111 extends ImplicitPartialThetaSequence {

  /** Construct the sequence. */
  public A193111() {
    super(Kind.PARTIAL, 1);
  }
}
