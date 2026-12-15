package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024765 Every prefix prime in base 5 (written in base 5).
 * @author Georg Fischer
 */
public class A024765 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024765() {
    super(5, false, Output.DIGITS);
  }
}
