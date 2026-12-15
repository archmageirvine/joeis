package irvine.oeis.a127;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A127890 Largest n-digit right-truncatable prime.
 * @author Georg Fischer
 */
public class A127890 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A127890() {
    super(10, false, Output.MAX);
  }
}
