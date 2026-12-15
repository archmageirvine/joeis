package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112590
 * @author Gregory Morse
 */
public class A112590 extends LambdaSequence {

  /** Construct the sequence. */
  public A112590() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 9));
  }
}
