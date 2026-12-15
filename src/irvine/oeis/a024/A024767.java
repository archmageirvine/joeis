package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024767 Every prefix prime in base 7 (written in base 7).
 * @author Georg Fischer
 */
public class A024767 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024767() {
    super(7, false, Output.DIGITS);
  }
}
