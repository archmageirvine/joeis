package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A328855 Number of factorizations of n into numbers with an odd number of distinct prime factors.
 * @author Gregory Morse
 */
public class A328855 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A328855() {
    super(n -> (Functions.OMEGA.i(n) & 1) != 0, false);
  }
}
