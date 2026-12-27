package irvine.oeis.a226;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A226099 Positive integers that yield a prime when their most significant (i.e., leftmost) decimal digit is removed.
 * @author Gregory Morse
 */
public class A226099 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A226099() {
    super(1, 1, n -> DigitEdits.dropFirst(Long.toString(n)).isPrime());
  }
}
