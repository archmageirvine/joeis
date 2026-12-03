package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112440 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 9.
 * @author Gregory Morse
 */
public class A112440 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112440() {
    super(10, 9);
  }
}
