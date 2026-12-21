package irvine.oeis.a350;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A350814 Numbers m such that the largest digit in the decimal expansion of 1/m is 3.
 * @author Gregory Morse
 */
public class A350814 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A350814() {
    super((1 << 4) - 1, 1 << 3);
  }
}
