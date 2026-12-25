package irvine.oeis.a274;

import irvine.oeis.gf.MonomialPowerIdentitySequence;

/**
 * A274396 G.f. A(x) satisfies: A(x)^3 - 3*A(x)^4 = A(x^3).
 * @author Gregory Morse
 */
public class A274396 extends MonomialPowerIdentitySequence {

  /** Construct the sequence. */
  public A274396() {
    super(3, false);
  }
}
