package irvine.oeis.a352;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352158 Numbers m such that the smallest digit in the decimal expansion of 1/m is 4, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352158 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A352158() {
    super(1024 - (1 << 4), 1 << 4);
  }
}
