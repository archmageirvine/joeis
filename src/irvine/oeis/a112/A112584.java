package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112584
 * @author Gregory Morse
 */
public class A112584 extends LambdaSequence {

  /** Construct the sequence. */
  public A112584() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 5));
  }
}
