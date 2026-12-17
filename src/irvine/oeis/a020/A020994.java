package irvine.oeis.a020;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A020994 Primes that are both left-truncatable and right-truncatable.
 * @author Georg Fischer
 */
public class A020994 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A020994() {
    super(10, false, Output.BOTH);
  }
}
