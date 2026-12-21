package irvine.oeis.a341;

import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A341383 Numbers m such that the largest digit in the decimal expansion of 1/m is 2.
 * @author Gregory Morse
 */
public class A341383 extends ReciprocalDigitSequence {

  /** Construct the sequence. */
  public A341383() {
    super((1 << 3) - 1, 1 << 2);
  }
}
