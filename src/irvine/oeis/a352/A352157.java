package irvine.oeis.a352;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352157 Numbers m such that the smallest digit in the decimal expansion of 1/m is 3, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352157 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A352157() {
    super(1024 - (1 << 3), 1 << 3);
  }
}
