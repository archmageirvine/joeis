package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112433 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 2.
 * @author Gregory Morse
 */
public class A112433 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112433() {
    super(10, 2);
  }
}
