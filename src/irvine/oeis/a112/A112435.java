package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112435 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 4.
 * @author Gregory Morse
 */
public class A112435 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112435() {
    super(10, 4);
  }
}
