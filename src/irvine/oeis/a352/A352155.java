package irvine.oeis.a352;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352155 Numbers m such that the smallest digit in the decimal expansion of 1/m is 1, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352155 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A352155() {
    super(1024 - (1 << 1), 1 << 1);
  }
}
