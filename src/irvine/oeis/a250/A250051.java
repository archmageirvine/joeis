package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250051 Numbers n such that m = floor(n/5) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250051 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250051() {
    super(5, false);
  }
}
