package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024766 Every prefix prime in base 6 (written in base 6).
 * @author Georg Fischer
 */
public class A024766 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024766() {
    super(6, false, Output.DIGITS);
  }
}
