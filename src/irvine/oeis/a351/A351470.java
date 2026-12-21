package irvine.oeis.a351;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A351470 Numbers m such that the largest digit in the decimal expansion of 1/m is 4.
 * @author Gregory Morse
 */
public class A351470 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A351470() {
    super((1 << 5) - 1, 1 << 4);
  }
}
