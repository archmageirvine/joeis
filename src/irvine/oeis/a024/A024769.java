package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024769 Every prefix prime in base 9 (written in base 9).
 * @author Sean A. Irvine
 */
public class A024769 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024769() {
    super(9, false, Output.DIGITS);
  }
}
