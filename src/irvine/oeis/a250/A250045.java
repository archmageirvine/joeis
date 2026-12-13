package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250045 Numbers n such that m = floor(n/8) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250045 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250045() {
    super(8, false);
  }
}
