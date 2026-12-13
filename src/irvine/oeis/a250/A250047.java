package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250047 Numbers n such that m = floor(n/7) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250047 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250047() {
    super(7, false);
  }
}
