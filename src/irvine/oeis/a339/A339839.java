package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A339839 Number of factorizations of n into distinct primes or semiprimes.
 * @author Gregory Morse
 */
public class A339839 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A339839() {
    super(n -> Functions.BIG_OMEGA.i(n) <= 2, true);
  }
}
