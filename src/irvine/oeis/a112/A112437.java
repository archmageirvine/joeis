package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112437 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 6.
 * @author Gregory Morse
 */
public class A112437 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112437() {
    super(10, 6);
  }
}
