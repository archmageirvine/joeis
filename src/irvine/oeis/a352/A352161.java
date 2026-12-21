package irvine.oeis.a352;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352161 Numbers m such that the smallest digit in the decimal expansion of 1/m is k = 8, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352161 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A352161() {
    super(1024 - (1 << 8), 1 << 8);
  }
}
