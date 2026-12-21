package irvine.oeis.a351;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A351472 Numbers m such that the largest digit in the decimal expansion of 1/m is 6.
 * @author Gregory Morse
 */
public class A351472 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A351472() {
    super((1 << 7) - 1, 1 << 6);
  }
}
