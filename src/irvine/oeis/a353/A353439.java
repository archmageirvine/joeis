package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353439 Integers m such that the decimal expansion of 1/m contains the digit 3.
 * @author Gregory Morse
 */
public class A353439 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353439() {
    super(1023, 1 << 3);
  }
}
