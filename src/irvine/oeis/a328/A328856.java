package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A328856 Number of factorizations of n into distinct numbers with an odd number of distinct prime factors.
 * @author Gregory Morse
 */
public class A328856 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A328856() {
    super(n -> (Functions.OMEGA.i(n) & 1) != 0, true);
  }
}
