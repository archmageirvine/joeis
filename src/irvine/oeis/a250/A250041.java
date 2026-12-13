package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250041 Numbers n such that m = floor(n/10) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250041 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250041() {
    super(10, false);
  }
}
