package irvine.oeis.a351;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A351471 Numbers m such that the largest digit in the decimal expansion of 1/m is 5.
 * @author Gregory Morse
 */
public class A351471 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A351471() {
    super((1 << 6) - 1, 1 << 5);
  }
}
