package irvine.oeis.a092;

import irvine.oeis.a001.A001850;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A092830 Central Delannoy numbers that are primes.
 * @author Georg Fischer
 */
public class A092830 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A092830() {
    super(new A001850());
  }
}
