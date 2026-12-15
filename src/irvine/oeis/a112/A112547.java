package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112547
 * @author Gregory Morse
 */
public class A112547 extends LambdaSequence {

  /** Construct the sequence. */
  public A112547() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 2));
  }
}
