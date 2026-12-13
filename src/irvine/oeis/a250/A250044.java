package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250044 Numbers n such that m = floor(n/8) is coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250044 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250044() {
    super(8, true);
  }
}
