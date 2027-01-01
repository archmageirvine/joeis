package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A353337 Number of ways to write n as a product of the terms of A028260 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353337 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A353337() {
    super(d -> (Functions.BIG_OMEGA.i(d) & 1) == 0, false);
  }
}
