package irvine.oeis.a377;

import irvine.oeis.gf.MonomialPowerIdentitySequence;

/**
 * A377256 G.f. A(x) satisfies A(x)^3 = A(x^3) + 3*A(x^4).
 * @author Gregory Morse
 */
public class A377256 extends MonomialPowerIdentitySequence {

  /** Construct the sequence. */
  public A377256() {
    super(3, true);
  }
}
