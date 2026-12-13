package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250050 Numbers n such that m = floor(n/5) is coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250050 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250050() {
    super(5, true);
  }
}
