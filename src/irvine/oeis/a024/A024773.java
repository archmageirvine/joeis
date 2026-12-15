package irvine.oeis.a024;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A024773 Every prefix and suffix prime in base 5 (written in base 5).
 * @author Georg Fischer
 */
public class A024773 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A024773() {
    super(5, false, Output.BOTH);
  }
}
