package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112395 Next term is the sum of the previous 10 digits in the sequence.
 * @author Gregory Morse
 */
public class A112395 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112395() {
    super(10, 1);
  }
}
