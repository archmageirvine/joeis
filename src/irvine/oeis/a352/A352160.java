package irvine.oeis.a352;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352160 Numbers m such that the smallest digit in the decimal expansion of 1/m is k = 6, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352160 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A352160() {
    super(1024 - (1 << 6), 1 << 6);
  }
}
