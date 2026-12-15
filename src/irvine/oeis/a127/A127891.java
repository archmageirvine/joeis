package irvine.oeis.a127;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A127891 Smallest n-digit left-truncatable prime.
 * @author Georg Fischer
 */
public class A127891 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A127891() {
    super(10, true, Output.MIN);
  }
}
