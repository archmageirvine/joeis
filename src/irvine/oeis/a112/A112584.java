package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112584 Lengths of the loop of the sequences "Sum of last n digits" beginning with (n-1) zeros followed by digit 5.
 * @author Gregory Morse
 */
public class A112584 extends LambdaSequence {

  /** Construct the sequence. */
  public A112584() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 5));
  }
}
