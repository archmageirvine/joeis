package irvine.oeis.a112;

import irvine.oeis.RollingDigitSumSequence;

/**
 * A112434 Next term is the sum of the last 10 digits in the sequence, beginning with a(10) = 3.
 * @author Gregory Morse
 */
public class A112434 extends RollingDigitSumSequence {

  /** Construct the sequence. */
  public A112434() {
    super(10, 3);
  }
}
