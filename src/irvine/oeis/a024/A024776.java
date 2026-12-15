package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024776 Every prefix and suffix prime in base 8 (written in base 8).
 * @author Georg Fischer
 */
public class A024776 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024776() {
    super(8, false, Output.BOTH);
  }
}
