package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112436 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 5.
 * @author Gregory Morse
 */
public class A112436 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112436() {
    super(10, 5);
  }
}
