package irvine.oeis.a250;

import irvine.oeis.DigitTruncationCoprimality;

/**
 * A250046 Numbers n such that m = floor(n/7) is coprime to n and, if nonzero, m is also a term of the sequence.
 * @author Gregory Morse
 */
public class A250046 extends DigitTruncationCoprimality {

  /** Construct the sequence. */
  public A250046() {
    super(7, true);
  }
}
