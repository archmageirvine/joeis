package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353440 Integers m such that the decimal expansion of 1/m contains the digit 4.
 * @author Gregory Morse
 */
public class A353440 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353440() {
    super(1023, 1 << 4);
  }
}
