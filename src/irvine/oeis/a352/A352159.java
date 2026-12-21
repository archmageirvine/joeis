package irvine.oeis.a352;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352159 Numbers m such that the smallest digit in the decimal expansion of 1/m is 5, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352159 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A352159() {
    super(1024 - (1 << 5), 1 << 5);
  }
}
