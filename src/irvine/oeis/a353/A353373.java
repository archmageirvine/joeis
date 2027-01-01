package irvine.oeis.a353;

import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A353373 Number of ways to write n as a product of the terms of A325698 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353373 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A353373() {
    super(d -> A353353.balance(d) == 0, false);
  }
}
