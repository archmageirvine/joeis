package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112546
 * @author Gregory Morse
 */
public class A112546 extends LambdaSequence {

  /** Construct the sequence. */
  public A112546() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 1));
  }
}
