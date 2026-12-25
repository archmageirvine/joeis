package irvine.oeis.a273;

import irvine.oeis.gf.MonomialPowerIdentitySequence;

/**
 * A273095 G.f. A(x) satisfies: A(x)^2 - 2*A(x)^3 = A(x^2).
 * @author Gregory Morse
 */
public class A273095 extends MonomialPowerIdentitySequence {

  /** Construct the sequence. */
  public A273095() {
    super(2, false);
  }
}
