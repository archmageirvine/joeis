package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024764 Every prefix prime in base 4 (written in base 4).
 * @author Georg Fischer
 */
public class A024764 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024764() {
    super(4, false, Output.DIGITS);
  }
}
