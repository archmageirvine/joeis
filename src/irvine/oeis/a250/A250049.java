package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250049 Numbers n such that m = floor(n/6) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250049 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250049() {
    super(6, false);
  }
}
