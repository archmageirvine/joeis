package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250043 Numbers n such that m = floor(n/9) is not coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250043 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250043() {
    super(9, false);
  }
}
