package irvine.oeis.a351;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A351474 Numbers m such that the largest digit in the decimal expansion of 1/m is 8.
 * @author Gregory Morse
 */
public class A351474 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A351474() {
    super((1 << 9) - 1, 1 << 8);
  }
}
