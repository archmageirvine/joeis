package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A320732 Number of factorizations of n into primes or semiprimes.
 * @author Gregory Morse
 */
public class A320732 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A320732() {
    super(n -> Functions.BIG_OMEGA.i(n) <= 2, false);
  }
}
