package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353442 Integers m such that the decimal expansion of 1/m contains the digit 6.
 * @author Gregory Morse
 */
public class A353442 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353442() {
    super(1023, 1 << 6);
  }
}
