package irvine.oeis.a050;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A050986 Number of n-digit right-truncatable primes.
 * @author Georg Fischer
 */
public class A050986 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A050986() {
    super(10, false, Output.COUNT);
  }
}
