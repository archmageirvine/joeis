package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024774 Every prefix and suffix prime in base 6 (written in base 6).
 * @author Georg Fischer
 */
public class A024774 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024774() {
    super(6, false, Output.BOTH);
  }
}
