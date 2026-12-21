package irvine.oeis.a353;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A353444 Integers m such that the decimal expansion of 1/m contains the digit 8.
 * @author Gregory Morse
 */
public class A353444 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A353444() {
    super(1023, 1 << 8);
  }
}
