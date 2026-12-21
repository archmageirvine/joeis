package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353438 Integers m such that the decimal expansion of 1/m contains the digit 2.
 * @author Gregory Morse
 */
public class A353438 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353438() {
    super(1023, 1 << 2);
  }
}
