package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250036 Numbers n such that m = floor(n/4) is coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250036 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250036() {
    super(4, true);
  }
}
