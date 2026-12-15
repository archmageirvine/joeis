package irvine.oeis.a237;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A237602 Largest prime with n hexadecimal digits which is a right-truncatable prime in base 16.
 * @author Georg Fischer
 */
public class A237602 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A237602() {
    super(16, false, Output.MAX);
  }
}
