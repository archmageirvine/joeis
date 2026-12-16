package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112589 Lengths of the loop of the sequences "Sum of last n digits" beginning with (n-1) zeros followed by digit 8.
 * @author Gregory Morse
 */
public class A112589 extends LambdaSequence {

  /** Construct the sequence. */
  public A112589() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 8));
  }
}
