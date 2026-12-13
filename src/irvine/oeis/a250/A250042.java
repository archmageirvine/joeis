package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250042 Numbers n such that m = floor(n/9) is coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250042 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250042() {
    super(9, true);
  }
}
