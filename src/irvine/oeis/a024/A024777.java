package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024777 Every prefix and suffix prime in base 9 (written in base 9).
 * @author Georg Fischer
 */
public class A024777 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024777() {
    super(9, false, Output.BOTH);
  }
}
