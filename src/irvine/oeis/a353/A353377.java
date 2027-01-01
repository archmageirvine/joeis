package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A353377 Number of ways to write n as a product of the terms of A345452 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353377 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A353377() {
    super(d -> (Functions.BIG_OMEGA.i(d) & 1) == 0 && (Functions.VALUATION.i(d, 2) & 1) == 0, false);
  }
}
