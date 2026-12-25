package irvine.oeis.a377;

import irvine.oeis.gf.MonomialPowerIdentitySequence;

/**
 * A377258 G.f. A(x) satisfies A(x)^7 = A(x^7) + 7*A(x^8).
 * @author Gregory Morse
 */
public class A377258 extends MonomialPowerIdentitySequence {

  /** Construct the sequence. */
  public A377258() {
    super(7, true);
  }
}
