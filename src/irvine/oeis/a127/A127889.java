package irvine.oeis.a127;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A127889 Smallest n-digit right-truncatable prime.
 * @author Georg Fischer
 */
public class A127889 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A127889() {
    super(10, false, Output.MIN);
  }
}
