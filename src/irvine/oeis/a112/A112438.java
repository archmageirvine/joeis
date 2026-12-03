package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112438 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 7.
 * @author Gregory Morse
 */
public class A112438 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112438() {
    super(10, 7);
  }
}
