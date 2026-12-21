package irvine.oeis.a351;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A351473 Numbers m such that the largest digit in the decimal expansion of 1/m is 7.
 * @author Gregory Morse
 */
public class A351473 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A351473() {
    super((1 << 8) - 1, 1 << 7);
  }
}
