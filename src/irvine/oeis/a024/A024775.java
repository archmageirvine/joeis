package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024775 Every prefix and suffix prime in base 7 (written in base 7).
 * @author Georg Fischer
 */
public class A024775 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024775() {
    super(7, false, Output.BOTH);
  }
}
