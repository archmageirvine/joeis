package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112439 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 8.
 * @author Gregory Morse
 */
public class A112439 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112439() {
    super(10, 8);
  }
}
