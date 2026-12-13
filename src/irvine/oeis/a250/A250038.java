package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250038 Numbers n such that m = floor(n/16) is coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250038 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250038() {
    super(16, true);
  }
}
