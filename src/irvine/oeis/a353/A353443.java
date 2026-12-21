package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353443 Integers m such that the decimal expansion of 1/m contains the digit 7.
 * @author Gregory Morse
 */
public class A353443 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353443() {
    super(1023, 1 << 7);
  }
}
