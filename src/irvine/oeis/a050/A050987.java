package irvine.oeis.a050;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A050987 Number of n-digit left-truncatable primes.
 * @author Georg Fischer
 */
public class A050987 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A050987() {
    super(10, true, Output.COUNT);
  }
}
