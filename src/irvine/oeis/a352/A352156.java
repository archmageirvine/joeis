package irvine.oeis.a352;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352156 Numbers m such that the smallest digit in the decimal expansion of 1/m is 2, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352156 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A352156() {
    super(1024 - (1 << 2), 1 << 2);
  }
}
