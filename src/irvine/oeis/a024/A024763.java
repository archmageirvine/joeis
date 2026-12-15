package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024763 Every prefix prime in base 3 (written in base 3).
 * @author Georg Fischer
 */
public class A024763 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024763() {
    super(3, false, Output.DIGITS);
  }
}
