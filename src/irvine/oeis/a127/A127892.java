package irvine.oeis.a127;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A127892 Largest n-digit left-truncatable prime.
 * @author Georg Fischer
 */
public class A127892 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A127892() {
    super(10, true, Output.MAX);
  }
}
