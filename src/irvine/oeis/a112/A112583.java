package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112583
 * @author Gregory Morse
 */
public class A112583 extends LambdaSequence {

  /** Construct the sequence. */
  public A112583() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 4));
  }
}
