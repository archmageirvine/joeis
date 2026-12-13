package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250037 Numbers n such that m = floor(n/4) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250037 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250037() {
    super(4, false);
  }
}
