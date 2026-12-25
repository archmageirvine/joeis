package irvine.oeis.a377;

import irvine.oeis.gf.MonomialPowerIdentitySequence;

/**
 * A377257 G.f. A(x) satisfies A(x)^5 = A(x^5) + 5*A(x^6).
 * @author Gregory Morse
 */
public class A377257 extends MonomialPowerIdentitySequence {

  /** Construct the sequence. */
  public A377257() {
    super(5, true);
  }
}
