package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250039 Numbers n such that m = floor(n/16) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250039 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250039() {
    super(16, false);
  }
}
