package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A339889 Products of distinct primes or semiprimes.
 * @author Gregory Morse
 */
public class A339889 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A339889() {
    super(1, 1, new RestrictedFactorizationSequence(d -> Functions.BIG_OMEGA.i(d) <= 2, true), t -> t.signum() > 0);
  }
}
