package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353441 Integers m such that the decimal expansion of 1/m contains the digit 5.
 * @author Gregory Morse
 */
public class A353441 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353441() {
    super(1023, 1 << 5);
  }
}
