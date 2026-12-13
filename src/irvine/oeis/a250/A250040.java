package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250040 Numbers n such that m = floor(n/10) is coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250040 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250040() {
    super(10, true);
  }
}
