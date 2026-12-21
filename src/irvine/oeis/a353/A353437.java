package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353437 Integers m such that the decimal expansion of 1/m contains the digit 1.
 * @author Gregory Morse
 */
public class A353437 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353437() {
    super(1023, 1 << 1);
  }
}
